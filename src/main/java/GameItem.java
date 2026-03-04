public abstract class GameItem {
    protected String itemName;
    protected GameItem itemStrength;

    void setItemName(String itemName) {
        this.itemName = itemName.toLowerCase();
    }

    void setItemStrength(GameItem itemStrength){
        this.itemStrength = itemStrength;
    }

    boolean beatsItem(GameItem item){
        return itemStrength == item;
    }

    public abstract void winningMessage();
}
