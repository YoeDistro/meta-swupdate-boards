FILESEXTRAPATHS:prepend := "${THISDIR}/files:"

SRC_URI:append:stm32mp25-eval = " file://0001-arm64-dts-st-add-MMC-aliases-on-stm32mp257f-ev1.patch"

KERNEL_CONFIG_FRAGMENTS:append:stm32mp25-eval = " \
    ${@bb.utils.contains_any('MACHINE_FEATURES', 'gpu nogpu', '', '${UNPACKDIR}/features/optional-fragment-08-disable-etnaviv.config', d)} \
"
