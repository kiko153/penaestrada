WebView w = new WebView(this);
w.getSettings().setJavaScriptEnabled(true);
w.loadUrl("https://login.seuservico.com");
setContentView(w);