static class Singleton {

    private static final Singleton instance = null;
    private static String value;
    private Singleton() {

    }

    public static Singleton getInstance()
    {
        if (instance != null)
        {
            return instance;
        }
        Singleton instance = new Singleton();
        return instance;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
    
}
