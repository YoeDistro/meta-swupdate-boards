RDEPENDS:${PN}:append:stm32mp25-eval = " \
    ${@bb.utils.contains('COMBINED_FEATURES', 'initrd', '${INITRD_PACKAGE}', '', d)} \
"
