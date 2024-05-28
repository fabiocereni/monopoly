public enum Color {
    BLACK(""),
    BLUE("\033[34m"),
    GREEN("\033[32m"),
    YELLOW("\033[33m"),
    RED("\033[31m"),
    GREY("\033[37m"),
    PINK("\033[35m"),
    LIGHT_BLUE("\033[36m"),
    BROWN("\033[94m"),
    RESET("\033[00m");

    private String code;

    Color(String code){
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
