# ColorPlugin

A plugin for minecraft 1.8.9 that serves to color player names, very useful for uhc.

# Quickstart

You can use the compiled `uhc-color.jar` in `/build`, drag it in `/plugins` in your server and launch the server !

Then, in MineCraft, you can use it three differents ways :

```mc
/color
````

It will open a GUI where you can choose which player to color, then open the GUI for choosing which color to use.

```mc
/color Alice
```

It will open the GUI for choosing which color to use, and color the player's name.

```mc
/color Alice Bob Majory
```

It will open the GUI for choosing which color to use, and color the players' name. 

# Dev & Compilation

For compiling the project, you need [`Java` & `JavaC`](https://openjdk.org/) installed. You also need a `spigot.jar` of Mc version 1.8.9. To obtain it, built in with [Spigot BuildTool](https://www.spigotmc.org/wiki/buildtools/).

If you have Eclipse, you can build the project with it. Else, you can use the following commands :

Compilation :

```bash
javac -cp spigot.jar -d bin $(find src -name "*.java")
```

If there is a deprecation error, you can add `@Deprecated` on modules / classes that produce the error(s).

To create the package, run :

```bash
jar cf uhc-color.jar -C bin . -C . plugin.yml
```

# License

This plugin is licensed under [MIT](./LICENSE-MIT) license.
