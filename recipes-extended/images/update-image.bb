DESCRIPTION = "Example image demonstrating how to build SWUpdate compound image"

LICENSE = "MIT"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/MIT;md5=0835ade698e0bcf8506ecda2f7b4f302"

inherit swupdate

SRC_URI = "\
    file://emmcsetup.lua \
    file://sw-description \
"

# images to build before building swupdate image
IMAGE_DEPENDS = "core-image-full-cmdline"

# images and files that will be included in the .swu image
SWUPDATE_IMAGES = "core-image-full-cmdline"
SWUPDATE_IMAGES:stm32mp25-eval = " \
    fip/fip-stm32mp257f-ev1-optee-sdcard.bin \
    core-image-full-cmdline-${DISTRO}-${MACHINE}.splitted-bootfs.ext4 \
    core-image-full-cmdline-${DISTRO}-${MACHINE}.rootfs.ext4.gz \
"

SWUPDATE_IMAGES_FSTYPES[core-image-full-cmdline] = ".rootfs.ext4.gz"
