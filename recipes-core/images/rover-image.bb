SUMMARY = "image of rpi4 for a rover"
LICENSE = "MIT"

inherit core-image

IMAGE_INSTALL:append = " \
    openssh \
    htop \
    nano \
    vim \
    systemd \
    opencv \
"
