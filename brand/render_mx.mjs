const { Resvg } = require('@resvg/resvg-js');
const fs = require('fs');
const jobs = [
  // deliverables
  ['brand/src/mx-app-icon.svg',   'brand/mx-app-icon-1024.png', 1024],
  ['brand/src/mx-primary.svg',    'brand/mx-primary.png',       1440],
  ['brand/src/mx-secondary.svg',  'brand/mx-secondary.png',     1024],
  ['brand/src/mx-mono-white.svg', 'brand/mx-mono-white.png',    1440],
  ['brand/src/mx-mono-black.svg', 'brand/mx-mono-black.png',    1440],
  // legacy launcher tiles
  ['brand/src/mx-app-icon.svg', 'app/src/main/res/mipmap-mdpi/ic_launcher.png', 48],
  ['brand/src/mx-app-icon.svg', 'app/src/main/res/mipmap-hdpi/ic_launcher.png', 72],
  ['brand/src/mx-app-icon.svg', 'app/src/main/res/mipmap-xhdpi/ic_launcher.png', 96],
  ['brand/src/mx-app-icon.svg', 'app/src/main/res/mipmap-xxhdpi/ic_launcher.png', 144],
  ['brand/src/mx-app-icon.svg', 'app/src/main/res/mipmap-xxxhdpi/ic_launcher.png', 192],
  // adaptive background
  ['brand/src/mx-background.svg', 'app/src/main/res/mipmap-mdpi/ic_launcher_background.png', 108],
  ['brand/src/mx-background.svg', 'app/src/main/res/mipmap-hdpi/ic_launcher_background.png', 162],
  ['brand/src/mx-background.svg', 'app/src/main/res/mipmap-xhdpi/ic_launcher_background.png', 216],
  ['brand/src/mx-background.svg', 'app/src/main/res/mipmap-xxhdpi/ic_launcher_background.png', 324],
  ['brand/src/mx-background.svg', 'app/src/main/res/mipmap-xxxhdpi/ic_launcher_background.png', 432],
  // adaptive foreground
  ['brand/src/mx-foreground.svg', 'app/src/main/res/mipmap-mdpi/ic_launcher_foreground.png', 108],
  ['brand/src/mx-foreground.svg', 'app/src/main/res/mipmap-hdpi/ic_launcher_foreground.png', 162],
  ['brand/src/mx-foreground.svg', 'app/src/main/res/mipmap-xhdpi/ic_launcher_foreground.png', 216],
  ['brand/src/mx-foreground.svg', 'app/src/main/res/mipmap-xxhdpi/ic_launcher_foreground.png', 324],
  ['brand/src/mx-foreground.svg', 'app/src/main/res/mipmap-xxxhdpi/ic_launcher_foreground.png', 432],
  // themed icon (monochrome)
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/mipmap-mdpi/ic_launcher_monochrome.png', 108],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/mipmap-hdpi/ic_launcher_monochrome.png', 162],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/mipmap-xhdpi/ic_launcher_monochrome.png', 216],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/mipmap-xxhdpi/ic_launcher_monochrome.png', 324],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/mipmap-xxxhdpi/ic_launcher_monochrome.png', 432],
  // in-app logo (drawer + settings)
  ['brand/src/mx-foreground.svg', 'app/src/main/res/drawable/maginx_logo.png', 384],
  // notification small icons (white silhouette)
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/drawable-mdpi/ic_stat_maginx.png', 24],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/drawable-hdpi/ic_stat_maginx.png', 36],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/drawable-xhdpi/ic_stat_maginx.png', 48],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/drawable-xxhdpi/ic_stat_maginx.png', 72],
  ['brand/src/mx-monochrome.svg', 'app/src/main/res/drawable-xxxhdpi/ic_stat_maginx.png', 96],
];
for (const [svg, out, w] of jobs) {
  const r = new Resvg(fs.readFileSync(svg, 'utf8'), { fitTo: { mode: 'width', value: w } });
  fs.writeFileSync(out, r.render().asPng());
  console.log('OK', out, w);
}
