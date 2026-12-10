// イベント一覧：地域の絞り込み
// パソコンの幅では左にいつも開いておく。スマホでは「地域で絞り込む」を押すと開く。
(() => {
  const panel = document.getElementById('area-panel');
  if (!panel) return;
  const wide = window.matchMedia('(min-width: 900px)');
  function apply() {
    if (wide.matches) {
      panel.open = true;
    }
  }
  apply();
  wide.addEventListener('change', apply);
})();
