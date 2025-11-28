import java.util.*;

interface PlugIn {
    void load();
    void execute();
    void unload();
}

class ImageEditorPlugin implements PlugIn {
    public void load() {
        System.out.println("Image Editor Plugin Loaded");
    }
    public void execute() {
        System.out.println("Editing Image...");
    }
    public void unload() {
        System.out.println("Image Editor Plugin Unloaded");
    }
}

class MusicEditorPlugin implements PlugIn {
    public void load() {
        System.out.println("Music Editor Plugin Loaded");
    }
    public void execute() {
        System.out.println("Editing Music...");
    }
    public void unload() {
        System.out.println("Music Editor Plugin Unloaded");
    }
}

public class PluginMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose Plugin: 1. Image  2. Music");
        int choice = sc.nextInt();

        PlugIn plugin;   // Upcasting

        if (choice == 1)
            plugin = new ImageEditorPlugin();
        else
            plugin = new MusicEditorPlugin();

        plugin.load();
        plugin.execute();
        plugin.unload();
        sc.close();
    }
}
