DESCRIPTION = "Custom minimal Qt image without Sato UI"

LICENSE = "MIT"

inherit core-image

IMAGE_FEATURES += "splash package-management x11-base ssh-server-dropbear hwcodecs"
IMAGE_FEATURES:remove = "x11-sato"
# Remove default Sato packagegroup
IMAGE_INSTALL:remove = "packagegroup-core-x11-sato"

# Add your custom one
IMAGE_INSTALL:append = " packagegroup-my-sato"
IMAGE_INSTALL:append = " matchbox-session-sato"

IMAGE_INSTALL:append = " qt xinit xserver-xorg"

TOOLCHAIN_HOST_TASK:append = " nativesdk-intltool nativesdk-glib-2.0"
TOOLCHAIN_HOST_TASK:remove:task-populate-sdk-ext = " nativesdk-intltool nativesdk-glib-2.0"

QB_MEM = '${@bb.utils.contains("DISTRO_FEATURES", "opengl", "-m 512", "-m 256", d)}'
QB_MEM:qemuarmv5 = "-m 256"
QB_MEM:qemumips = "-m 256"
