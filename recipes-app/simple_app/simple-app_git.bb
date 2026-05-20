SUMMARY = "Simple app using cmake"
DESCRIPTION = "Simple app used for tests purposes"
LICENSE = "MIT"

# DEPENDS = 


SRCREV = "7a9cae0868995762e7d36df518996172d0e4469e"
PV = "0.0.1+git${SRCPV}"
SRC_URI = "git://github.com:luispsm/simple_app.git"

S = ${WORKDIR}/git

inherit cmake

do_install() {
    install -d ${D}${bindir}
    install -m 0755 simple_app ${D}${bindir}
}
