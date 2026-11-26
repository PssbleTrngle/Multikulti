plugins {
    id("com.possible-triangle.neoforge")
}

neoforge {
    dependOn(project(":registrate-common"))

    injectInterfaces()
}

dependencies {
    modCompileOnlyApi(libs.registrate.neoforge)

    implementation(project(":core-common"))
    api(project(":core-neoforge")) { isTransitive = false }
}
