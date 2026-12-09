plugins {
	java
	alias(libs.plugins.run.paper)
}

version = providers.gradleProperty("plugin_version").get()
group = providers.gradleProperty("maven_group").get()

java.toolchain.languageVersion = JavaLanguageVersion.of(25)

repositories {
	maven("https://repo.papermc.io/repository/maven-public/") {
		name = "papermc"
	}
	mavenCentral()
}

dependencies {
	// Paper provides the server API at runtime. The plugin has no runtime dependencies to bundle.
	compileOnly(libs.paper.api)
}

tasks.withType<JavaCompile>().configureEach {
	options.release = 25
	options.encoding = "UTF-8"
}

tasks.runServer {
	minecraftVersion("26.3")
}
