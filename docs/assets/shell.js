(function () {
  "use strict";

  function el(tag, opts) {
    opts = opts || {};
    var node = document.createElement(tag);
    if (opts.className) node.className = opts.className;
    if (opts.text !== undefined) node.textContent = opts.text;
    if (opts.html !== undefined) node.innerHTML = opts.html;
    return node;
  }

  // ---- Renderers: each takes (bodyContainer, panelState) and paints one step's snapshot ----

  function renderArray(container, state) {
    container.innerHTML = "";
    // An empty collection is meaningful state (an empty heap, stack, or result
    // list), so say so explicitly rather than rendering a blank box.
    if (!state.values || state.values.length === 0) {
      container.appendChild(el("div", { className: "map-empty", text: "(empty)" }));
      return;
    }
    var row = el("div", { className: "array-row" });
    (state.values || []).forEach(function (v, i) {
      var box = el("div", { className: "array-box" });
      if (state.highlight && state.highlight.indexOf(i) !== -1) box.className += " highlight";
      if (state.matched && state.matched.indexOf(i) !== -1) box.className += " matched";
      box.appendChild(document.createTextNode(String(v)));
      (state.pointers || []).filter(function (p) { return p.index === i; }).forEach(function (p) {
        var label = el("div", { className: "pointer-label", text: p.label });
        box.appendChild(label);
      });
      row.appendChild(box);
    });
    container.appendChild(row);
  }

  // A grid is just several array rows stacked; state.values is an array of arrays.
  function renderGrid(container, state) {
    container.innerHTML = "";
    var wrap = el("div", { className: "grid-rows" });
    (state.values || []).forEach(function (rowValues, r) {
      var row = el("div", { className: "array-row" });
      rowValues.forEach(function (v, c) {
        var box = el("div", { className: "array-box" });
        var key = r + "," + c;
        if (state.highlight && state.highlight.indexOf(key) !== -1) box.className += " highlight";
        if (state.matched && state.matched.indexOf(key) !== -1) box.className += " matched";
        box.appendChild(document.createTextNode(String(v)));
        row.appendChild(box);
      });
      wrap.appendChild(row);
    });
    container.appendChild(wrap);
  }

  function renderMap(container, state) {
    container.innerHTML = "";
    var entries = state.entries || [];
    if (entries.length === 0) {
      container.appendChild(el("div", { className: "map-empty", text: "(empty)" }));
      return;
    }
    var wrap = el("div", { className: "map-entries" });
    entries.forEach(function (e) {
      var chip = el("span", { className: "map-entry" + (e.matched ? " matched" : "") });
      chip.textContent = (e.value === undefined) ? String(e.key) : (e.key + " → " + e.value);
      wrap.appendChild(chip);
    });
    container.appendChild(wrap);
  }

  // Singly-linked list: state.values is the node values in order; state.pointers label nodes by index.
  function renderChain(container, state) {
    container.innerHTML = "";
    var row = el("div", { className: "chain-row" });
    var values = state.values || [];
    values.forEach(function (v, i) {
      var box = el("div", { className: "chain-node" });
      if (state.highlight && state.highlight.indexOf(i) !== -1) box.className += " highlight";
      if (state.matched && state.matched.indexOf(i) !== -1) box.className += " matched";
      box.appendChild(document.createTextNode(String(v)));
      (state.pointers || []).filter(function (p) { return p.index === i; }).forEach(function (p) {
        var label = el("div", { className: "pointer-label", text: p.label });
        box.appendChild(label);
      });
      row.appendChild(box);
      if (i < values.length - 1) row.appendChild(el("span", { className: "chain-arrow", text: "→" }));
    });
    if (state.cycleTo !== undefined && state.cycleTo !== null) {
      row.appendChild(el("span", { className: "chain-arrow", text: "→" }));
      row.appendChild(el("span", { className: "chain-null", text: "↻ back to index " + state.cycleTo }));
    } else {
      row.appendChild(el("span", { className: "chain-null", text: values.length ? "→ null" : "null" }));
    }
    container.appendChild(row);
  }

  var SVG_NS = "http://www.w3.org/2000/svg";

  // Binary tree, rendered as SVG. Two authoring modes:
  //   1. state.levelOrder — a LeetCode-style array, e.g. [3,9,20,null,null,15,7], using heap
  //      indexing (children of i are 2i+1 and 2i+2). Positions are computed automatically, so
  //      pages never hand-author x/y. highlight/matched/pointers reference levelOrder indices.
  //   2. state.tree = { nodes: [{id, val, x, y}], edges: [{from, to}] } — explicit topology,
  //      for shapes that aren't a clean binary tree.
  function layoutFromLevelOrder(levelOrder) {
    var nodes = [];
    var edges = [];
    var depthOf = function (i) { return Math.floor(Math.log(i + 1) / Math.LN2); };
    var maxDepth = 0;
    levelOrder.forEach(function (v, i) {
      if (v === null || v === undefined) return;
      maxDepth = Math.max(maxDepth, depthOf(i));
    });

    var hGap = 46;
    var leafSlots = Math.pow(2, maxDepth);
    levelOrder.forEach(function (v, i) {
      if (v === null || v === undefined) return;
      var d = depthOf(i);
      var indexInLevel = i - (Math.pow(2, d) - 1);
      // Spread each level evenly across the same total width so parents sit above their children.
      var slotsAtDepth = Math.pow(2, d);
      var slotWidth = (leafSlots * hGap) / slotsAtDepth;
      var x = indexInLevel * slotWidth + slotWidth / 2 - 20;
      var y = d * 66;
      nodes.push({ id: i, val: v, x: x, y: y });
      var parent = Math.floor((i - 1) / 2);
      if (i > 0 && levelOrder[parent] !== null && levelOrder[parent] !== undefined) {
        edges.push({ from: parent, to: i });
      }
    });
    return { nodes: nodes, edges: edges };
  }

  function renderTree(container, state) {
    container.innerHTML = "";
    var tree = state.levelOrder ? layoutFromLevelOrder(state.levelOrder)
                                : (state.tree || { nodes: [], edges: [] });
    if (!tree.nodes.length) {
      container.appendChild(el("div", { className: "map-empty", text: "(empty tree — null)" }));
      return;
    }

    var minX = Infinity, maxX = 0, maxY = 0;
    tree.nodes.forEach(function (n) {
      minX = Math.min(minX, n.x);
      maxX = Math.max(maxX, n.x);
      maxY = Math.max(maxY, n.y);
    });
    var shift = minX - 10;
    var width = (maxX - shift) + 60, height = maxY + 62;

    var wrap = el("div", { className: "tree-svg-wrap" });
    var svg = document.createElementNS(SVG_NS, "svg");
    svg.setAttribute("width", width);
    svg.setAttribute("height", height);

    var byId = {};
    tree.nodes.forEach(function (n) { byId[n.id] = n; });

    tree.edges.forEach(function (e) {
      var from = byId[e.from], to = byId[e.to];
      if (!from || !to) return;
      var x1 = from.x - shift + 20, y1 = from.y + 22;
      var x2 = to.x - shift + 20, y2 = to.y + 22;
      // For directed graphs, stop the line at the node's edge and add an arrowhead
      // so prerequisite/dependency direction is visible rather than implied.
      if (state.directed) {
        var dx = x2 - x1, dy = y2 - y1;
        var len = Math.sqrt(dx * dx + dy * dy) || 1;
        var ux = dx / len, uy = dy / len;
        x1 += ux * 18; y1 += uy * 18;
        x2 -= ux * 20; y2 -= uy * 20;
      }
      var line = document.createElementNS(SVG_NS, "line");
      line.setAttribute("x1", x1);
      line.setAttribute("y1", y1);
      line.setAttribute("x2", x2);
      line.setAttribute("y2", y2);
      line.setAttribute("class", "tree-edge" + (e.active ? " active" : ""));
      svg.appendChild(line);

      if (state.directed) {
        var ang = Math.atan2(y2 - y1, x2 - x1);
        var head = document.createElementNS(SVG_NS, "polygon");
        var s = 7;
        var pts = [
          x2 + "," + y2,
          (x2 - s * Math.cos(ang - 0.4)) + "," + (y2 - s * Math.sin(ang - 0.4)),
          (x2 - s * Math.cos(ang + 0.4)) + "," + (y2 - s * Math.sin(ang + 0.4))
        ].join(" ");
        head.setAttribute("points", pts);
        head.setAttribute("class", "tree-arrowhead" + (e.active ? " active" : ""));
        svg.appendChild(head);
      }
    });

    tree.nodes.forEach(function (n) {
      var cx = n.x - shift + 20, cy = n.y + 22;
      var circle = document.createElementNS(SVG_NS, "circle");
      circle.setAttribute("cx", cx);
      circle.setAttribute("cy", cy);
      circle.setAttribute("r", 18);
      var cls = "tree-node-circle";
      if (state.highlight && state.highlight.indexOf(n.id) !== -1) cls += " highlight";
      if (state.matched && state.matched.indexOf(n.id) !== -1) cls += " matched";
      circle.setAttribute("class", cls);
      svg.appendChild(circle);

      var text = document.createElementNS(SVG_NS, "text");
      text.setAttribute("x", cx);
      text.setAttribute("y", cy);
      text.setAttribute("class", "tree-node-text");
      text.textContent = String(n.val);
      svg.appendChild(text);

      (state.pointers || []).filter(function (p) { return p.index === n.id; }).forEach(function (p) {
        var label = document.createElementNS(SVG_NS, "text");
        label.setAttribute("x", cx);
        label.setAttribute("y", cy - 25);
        label.setAttribute("class", "tree-pointer-label");
        label.textContent = p.label;
        svg.appendChild(label);
      });
    });

    wrap.appendChild(svg);
    container.appendChild(wrap);
  }

  // Bar chart: like renderArray, but bar height is proportional to value, so
  // height/elevation-style problems (water, histograms, temperatures, prices)
  // read as an actual picture instead of a row of numbered boxes.
  // state.waterLevels (optional): parallel array — extra height stacked on top
  // of each bar, rendered as a translucent "water" fill (for the two water problems).
  function renderBars(container, state) {
    container.innerHTML = "";
    if (!state.values || state.values.length === 0) {
      container.appendChild(el("div", { className: "map-empty", text: "(empty)" }));
      return;
    }
    var values = state.values || [];
    var nums = values.map(function (v) { return Number(v) || 0; });
    var waterLevels = state.waterLevels || [];
    var maxVal = 1;
    nums.forEach(function (v, i) { maxVal = Math.max(maxVal, v + (Number(waterLevels[i]) || 0)); });
    var maxHeightPx = 130;

    var row = el("div", { className: "bars-row" });
    values.forEach(function (v, i) {
      var col = el("div", { className: "bar-col" });
      var stack = el("div", { className: "bar-stack" });

      var waterLevel = Number(waterLevels[i]) || 0;
      if (waterLevel > 0) {
        var water = el("div", { className: "bar-water" });
        water.style.height = Math.round((waterLevel / maxVal) * maxHeightPx) + "px";
        stack.appendChild(water);
      }

      var bar = el("div", { className: "bar" });
      if (state.highlight && state.highlight.indexOf(i) !== -1) bar.className += " highlight";
      if (state.matched && state.matched.indexOf(i) !== -1) bar.className += " matched";
      bar.style.height = Math.max(4, Math.round((nums[i] / maxVal) * maxHeightPx)) + "px";
      (state.pointers || []).filter(function (p) { return p.index === i; }).forEach(function (p) {
        var label = el("div", { className: "pointer-label", text: p.label });
        bar.appendChild(label);
      });
      stack.appendChild(bar);

      col.appendChild(stack);
      col.appendChild(el("div", { className: "bar-value-label", text: String(v) }));
      row.appendChild(col);
    });
    container.appendChild(row);
  }

  var RENDERERS = {
    array: renderArray,
    grid: renderGrid,
    map: renderMap,
    chain: renderChain,
    tree: renderTree,
    graph: renderTree,
    bars: renderBars
  };

  // ---- Static page sections built once from problem metadata ----

  function buildHeader(root, problem) {
    var header = el("div", { className: "problem-header" });
    header.appendChild(el("h1", { text: problem.title }));
    var badges = el("div", { className: "badges" });
    if (problem.category) badges.appendChild(el("span", { className: "badge", text: problem.category }));
    if (problem.difficulty) {
      badges.appendChild(el("span", {
        className: "badge difficulty-" + problem.difficulty,
        text: problem.difficulty
      }));
    }
    header.appendChild(badges);
    root.appendChild(header);
  }

  // Creates a colored section card and returns it, so callers append their body into it.
  function section(root, variant, icon, title) {
    var box = el("div", { className: "section section-" + variant });
    box.appendChild(el("h2", { html: "<span>" + icon + "</span><span>" + title + "</span>" }));
    root.appendChild(box);
    return box;
  }

  function buildStatement(root, problem) {
    var box = section(root, "problem", "📋", "Problem");
    box.appendChild(el("p", { className: "statement", html: problem.statement }));
    if (problem.constraints && problem.constraints.length) {
      var ul = el("ul", { className: "constraints" });
      problem.constraints.forEach(function (c) { ul.appendChild(el("li", { html: c })); });
      box.appendChild(ul);
    }
  }

  function buildExamples(root, problem) {
    if (!problem.examples || !problem.examples.length) return;
    var box = section(root, "examples", "🎯", "Examples");
    problem.examples.forEach(function (ex) {
      var card = el("div", { className: "example-card" });
      card.appendChild(el("div", {
        className: "example-row",
        html: "<span class='example-tag in'>Input</span><code>" + ex.input + "</code>"
      }));
      card.appendChild(el("div", {
        className: "example-row",
        html: "<span class='example-tag out'>Output</span><code>" + ex.output + "</code>"
      }));
      if (ex.note) {
        card.appendChild(el("div", {
          className: "example-row",
          html: "<span class='example-tag why'>Why</span><span>" + ex.note + "</span>"
        }));
      }
      box.appendChild(card);
    });
  }

  function buildEdgeCases(root, problem) {
    if (!problem.edgeCases || !problem.edgeCases.length) return;
    var box = section(root, "edge", "⚠️", "Edge Cases to Watch");
    problem.edgeCases.forEach(function (ec) {
      var card = el("div", { className: "edge-case" });
      card.appendChild(el("div", { className: "edge-case-title", html: ec.case }));
      card.appendChild(el("div", { className: "edge-case-handling", html: ec.handling }));
      box.appendChild(card);
    });
  }

  function buildKeyInsight(root, problem) {
    if (!problem.keyInsight) return;
    var box = section(root, "insight", "💡", "Key Insight");
    box.appendChild(el("div", { className: "key-insight", html: problem.keyInsight }));
  }

  function buildBruteForce(root, problem) {
    if (!problem.bruteForce) return;
    var box = section(root, "brute", "🐌", "Brute Force (and why it's not enough)");
    var body = el("div", { className: "brute-force" });
    body.appendChild(el("div", { html: problem.bruteForce.approach }));
    if (problem.bruteForce.complexity) {
      body.appendChild(el("div", { className: "brute-force-complexity", html: "<strong>Complexity:</strong> " + problem.bruteForce.complexity }));
    }
    box.appendChild(body);
  }

  function buildApproach(root, problem) {
    if (!problem.approach) return;
    var box = section(root, "approach", "⚡", "Optimized Approach");
    box.appendChild(el("div", { className: "approach", html: problem.approach }));
  }

  function buildComplexity(root, problem) {
    if (!problem.complexity) return;
    var box = section(root, "complexity", "📊", "Complexity");
    var badges = el("div", { className: "complexity-badges" });
    badges.appendChild(el("span", { className: "complexity-badge", html: "<strong>⏱ Time:</strong> " + problem.complexity.time }));
    badges.appendChild(el("span", { className: "complexity-badge", html: "<strong>💾 Space:</strong> " + problem.complexity.space }));
    box.appendChild(badges);
    if (problem.complexity.explanation) {
      box.appendChild(el("div", { className: "complexity-explanation", html: problem.complexity.explanation }));
    }
  }

  function buildInteractive(root, problem) {
    var wrap = el("div", { className: "visual-section" });
    wrap.appendChild(el("h2", { html: "<span>👁</span><span>Visual Walkthrough</span>" }));
    wrap.appendChild(el("p", { className: "visual-intro", text: "The fastest way to understand this problem: step through the actual example below, one move at a time." }));
    root.appendChild(wrap);
    root = wrap;

    var panelEls = {};
    problem.panels.forEach(function (p) {
      var wrap = el("div", { className: "panel" });
      wrap.appendChild(el("h3", { text: p.label }));
      var body = el("div", { className: "panel-body" });
      wrap.appendChild(body);
      root.appendChild(wrap);
      panelEls[p.id] = { type: p.type, body: body };
    });

    var descEl = el("div", { className: "step-desc" });
    root.appendChild(descEl);

    var controls = el("div", { className: "controls" });
    var prevBtn = el("button", { text: "← Prev" });
    var nextBtn = el("button", { text: "Next →" });
    var slider = document.createElement("input");
    slider.type = "range";
    slider.min = "0";
    slider.max = String(problem.steps.length - 1);
    slider.value = "0";
    var stepCount = el("span", { });
    stepCount.id = "stepCount";
    controls.appendChild(prevBtn);
    controls.appendChild(slider);
    controls.appendChild(nextBtn);
    controls.appendChild(stepCount);
    root.appendChild(controls);
    root.appendChild(el("div", { className: "hint", text: "Tip: use the ←/→ arrow keys to step through." }));

    var current = 0;

    function render() {
      var step = problem.steps[current];
      Object.keys(step.panels).forEach(function (id) {
        var target = panelEls[id];
        if (!target) return;
        var renderer = RENDERERS[target.type];
        if (renderer) renderer(target.body, step.panels[id]);
      });
      descEl.textContent = step.description;
      slider.value = String(current);
      stepCount.textContent = "Step " + (current + 1) + " / " + problem.steps.length;
      prevBtn.disabled = current === 0;
      nextBtn.disabled = current === problem.steps.length - 1;
    }

    prevBtn.onclick = function () { current = Math.max(0, current - 1); render(); };
    nextBtn.onclick = function () { current = Math.min(problem.steps.length - 1, current + 1); render(); };
    slider.oninput = function (e) { current = Number(e.target.value); render(); };
    document.addEventListener("keydown", function (e) {
      if (e.key === "ArrowRight") nextBtn.click();
      if (e.key === "ArrowLeft") prevBtn.click();
    });

    render();
  }

  function init(problem) {
    var root = document.getElementById("app");
    buildHeader(root, problem);
    buildStatement(root, problem);
    buildExamples(root, problem);
    buildEdgeCases(root, problem);
    buildKeyInsight(root, problem);
    buildInteractive(root, problem);
    buildBruteForce(root, problem);
    buildApproach(root, problem);
    buildComplexity(root, problem);
  }

  window.Shell = { init: init, RENDERERS: RENDERERS };
})();
