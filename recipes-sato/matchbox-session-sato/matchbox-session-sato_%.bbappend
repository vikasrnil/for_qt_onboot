FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append = " file://session"

LIC_FILES_CHKSUM = "file://session;endline=3;md5=6f675b9554a41f84189288381aa9cb66"

do_install:append() {
    install -d ${D}${sysconfdir}/matchbox
    install -m 0755 ${WORKDIR}/session ${D}${sysconfdir}/matchbox/session
}
