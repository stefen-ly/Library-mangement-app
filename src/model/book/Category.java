package src.model.book;

public enum Category {
    FICTION("Fiction"),
    NON_FICTION("Non-Fiction"),
    SCIENCE("Science"),
    HISTORY("History"),
    TECHNOLOGY("Technology"),
    BIOGRAPHY("Biography"),
    EDUCATION("Education"),
    REFERENCE("Reference");
    
    private final String displayName;
    
    Category(String displayName) {
        this.displayName = displayName;
    }
    
    public String getDisplayName() {
        return displayName;
    }
}
