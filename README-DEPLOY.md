# Pogo Classic - GitHub Pages version

Hangman Hijinks, Swashbucks and Squelchies running in the browser with CheerpJ
(Poppit! is not included: it needs a socket back to its server, which static hosting can't provide).

## Deploy
1. Create a repository named exactly `YOURNAME.github.io` (a *user* site). A project site such as
   `YOURNAME.github.io/repo/` will NOT work: the games request files from the site root (`/applet/...`).
2. Upload everything in this folder to the repo root (keep `.nojekyll`; it must be there).
   Use git or drag-and-drop the *contents*; file names are case-sensitive on GitHub Pages.
3. Settings > Pages > Deploy from branch > `main` / root.
4. Open `https://YOURNAME.github.io/` and hard-refresh (Ctrl+F5) after every update, because
   browsers cache the old files.

If a game stays blank, press F12 and check the Network tab for red 404 lines and the Console for errors.
