plugins {
    id("application")
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.apache.commons:commons-lang3:3.12.0")
    implementation("org.slf4j:slf4j-simple:2.0.9")
}

application {
    mainClass = "gardlelab2.App"
}

// Простая задача
tasks.register("simpleTask") {
    doLast {
        println("=============================")
        println("Simple task works!")
        println("=============================")
    }
}

// Задача generateInfo
tasks.register("generateInfo") {
    doLast {
        println("Generating info file...")
        val infoDir = file("src/main/resources")
        infoDir.mkdirs()
        val infoFile = infoDir.resolve("info.txt")
        infoFile.writeText("Project: Gardlelab2")
        println("Info file created at: src/main/resources/info.txt")
    }
}

// Задача hello
tasks.register("hello") {
    doLast {
        println("Hello from Gradle!")
    }
}

// Задача showInfo
tasks.register("showInfo") {
    doLast {
        val infoFile = file("src/main/resources/info.txt")
        if (infoFile.exists()) {
            println("=== INFO.TXT CONTENT ===")
            println(infoFile.readText())
            println("========================")
        } else {
            println("info.txt not found. Run 'generateInfo' first.")
        }
    }
}