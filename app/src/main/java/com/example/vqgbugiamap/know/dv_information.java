package com.example.vqgbugiamap.know;

/**
 * Model đại diện cho 1 LOÀI ĐỘNG VẬT với đầy đủ thông tin chi tiết
 * Được hiển thị trong thẻ CardView trên trang Kiến Thức
 * Mỗi loài có: ảnh, tên, đặc điểm, thức ăn, vai trò, sinh sản
 */
public class dv_information {

    int dv_view;              // ID ảnh drawable của loài (ví dụ: R.drawable.dv_culinho)
    String dv_name;           // Nhãn "Tên:" (label)
    String dv_name_text;      // Tên loài (ví dụ: "Culi Nhỏ")
    String dv_features;       // Nhãn "Đặc điểm:" (label)
    String dv_features_text;  // Mô tả đặc điểm (ví dụ: "Mắt to tròn, lông mềm nâu vàng")
    String dv_feeding;        // Nhãn "Thức ăn:" (label)
    String dv_feeding_text;   // Mô tả thức ăn (ví dụ: "Côn trùng, trái cây")
    String dv_role;           // Nhãn "Vai trò:" (label)
    String dv_role_text;      // Mô tả vai trò sinh thái (ví dụ: "Phát tán hạt giống")
    String dv_bonding;        // Nhãn "Sinh sản:" (label)
    String dv_bonding_text;   // Mô tả sinh sản (ví dụ: "Đẻ 1-2 con/lứa")

    // === Getter & Setter cho từng trường ===

    public int getDv_view() { return dv_view; }
    public void setDv_view(int dv_view) { this.dv_view = dv_view; }

    public String getDv_name() { return dv_name; }
    public void setDv_name(String dv_name) { this.dv_name = dv_name; }

    public String getDv_name_text() { return dv_name_text; }
    public void setDv_name_text(String dv_name_text) { this.dv_name_text = dv_name_text; }

    public String getDv_features() { return dv_features; }
    public void setDv_features(String dv_features) { this.dv_features = dv_features; }

    public String getDv_features_text() { return dv_features_text; }
    public void setDv_features_text(String dv_features_text) { this.dv_features_text = dv_features_text; }

    public String getDv_feeding() { return dv_feeding; }
    public void setDv_feeding(String dv_feeding) { this.dv_feeding = dv_feeding; }

    public String getDv_feeding_text() { return dv_feeding_text; }
    public void setDv_feeding_text(String dv_feeding_text) { this.dv_feeding_text = dv_feeding_text; }

    public String getDv_role() { return dv_role; }
    public void setDv_role(String dv_role) { this.dv_role = dv_role; }

    public String getDv_role_text() { return dv_role_text; }
    public void setDv_role_text(String dv_role_text) { this.dv_role_text = dv_role_text; }

    public String getDv_bonding() { return dv_bonding; }
    public void setDv_bonding(String dv_bonding) { this.dv_bonding = dv_bonding; }

    public String getDv_bonding_text() { return dv_bonding_text; }
    public void setDv_bonding_text(String dv_bonding_text) { this.dv_bonding_text = dv_bonding_text; }

    /**
     * Constructor - Khởi tạo 1 loài động vật với đầy đủ thông tin
     * @param dv_view          ID ảnh drawable
     * @param dv_name          Nhãn "Tên:"
     * @param dv_name_text     Tên loài
     * @param dv_features      Nhãn "Đặc điểm:"
     * @param dv_features_text Mô tả đặc điểm
     * @param dv_feeding       Nhãn "Thức ăn:"
     * @param dv_feeding_text  Mô tả thức ăn
     * @param dv_role          Nhãn "Vai trò:"
     * @param dv_role_text     Mô tả vai trò
     * @param dv_bonding       Nhãn "Sinh sản:"
     * @param dv_bonding_text  Mô tả sinh sản
     */
    public dv_information(int dv_view, String dv_name,
                          String dv_name_text, String dv_features,
                          String dv_features_text, String dv_feeding,
                          String dv_feeding_text, String dv_role,
                          String dv_role_text, String dv_bonding,
                          String dv_bonding_text) {

        this.dv_view = dv_view;
        this.dv_name = dv_name;
        this.dv_name_text = dv_name_text;
        this.dv_features = dv_features;
        this.dv_features_text = dv_features_text;
        this.dv_feeding = dv_feeding;
        this.dv_feeding_text = dv_feeding_text;
        this.dv_role = dv_role;
        this.dv_role_text = dv_role_text;
        this.dv_bonding = dv_bonding;
        this.dv_bonding_text = dv_bonding_text;
    }
}
