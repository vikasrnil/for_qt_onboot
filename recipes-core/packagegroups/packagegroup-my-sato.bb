SUMMARY = "Minimal Sato launching Qt only"
LICENSE = "MIT"

inherit packagegroup

RDEPENDS:${PN} = "\
    matchbox-wm \
    matchbox-session \
    matchbox-theme-sato \
    xserver-xorg \
    xinit \
    qt \
    qtbase-plugins \
"
