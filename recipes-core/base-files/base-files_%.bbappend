do_install:append() {
    echo 'export QT_QPA_PLATFORM=wayland' >> ${D}/etc/profile
}
