package model;

// Represents a Roll having a name, rarity and type
public class Roll {
    private String name;
    private Rarity rarity;
    private Type type;

    // REQUIRES: itemName has a non-zero length
    // EFFECTS: name is set to itemName, rarity is set to itemRarity, type is set to itemType
    public Roll(String itemName, Rarity itemRarity, Type itemType) {
        this.name = itemName;
        this.rarity = itemRarity;
        this.type = itemType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Rarity getRarity() {
        return rarity;
    }

    public void setRarity(Rarity rarity) {
        this.rarity = rarity;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }
}

