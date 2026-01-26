package structures;

public class Save {

    public String Name;
    public String FullName;
    public String Path;
    public String SavedWhen;

    public Save(String name, String fullName, String path, String savedWhen) {
        this.Name = name;
        this.FullName = fullName;
        this.Path = path;
        this.SavedWhen = savedWhen;
    }

    public Save GetSave() {
        return this;
    }
}
