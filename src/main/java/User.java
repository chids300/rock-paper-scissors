public abstract class User {
    private int count = 0;
    protected String name;

    abstract int playTurn();
    abstract void setName();

    void incrementCounter() {
        count++;
    };

    int getCount() {
        return count;
    }
}
