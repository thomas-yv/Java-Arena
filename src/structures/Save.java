package structures;

public class Save {

    public String Name;
    public String Path;
    public String SavedWhen;

    public Save(String name, String path, String savedWhen) {
        this.Name = name;
        this.Path = path;
        this.SavedWhen = savedWhen;
    }

    public Save GetSave() {
        return this;
    }
}
