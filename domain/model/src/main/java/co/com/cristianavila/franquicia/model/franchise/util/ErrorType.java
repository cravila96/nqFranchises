package co.com.cristianavila.franquicia.model.franchise.util;

public enum ErrorType {
    E0001(400, "ERR001", "Franquicia ya existe"),
    E0002(400, "ERR002", "No existe el objeto a actualizar"),
    E0003(404, "ERR003", "Franquicia no encontrada"),
    E0010(500, "ERR010", "Error desconocido");

    private final int status;
    private final String code;
    private final String title;

    ErrorType(int status, String code, String title) {
        this.status = status;
        this.code = code;
        this.title = title;
    }


    public int status() {
        return status;
    }

    public String code() {
        return code;
    }

    public String title() {
        return title;
    }
}
