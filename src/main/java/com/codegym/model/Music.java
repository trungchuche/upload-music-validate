package com.codegym.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "music")
public class Music {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên bài hát không được để trống")
    @Size(max = 800, message = "Tên bài hát không vượt quá 800 ký tự")
    @Pattern(regexp = "^[^@;,.=\\-+\\\\/\\[\\]{}()!#$%^&*?<>|`~]*$", message = "Tên bài hát không được chứa ký tự đặc biệt")
    @Column(name = "ten_bai_hat")
    private String tenBaiHat;

    @NotBlank(message = "Nghệ sĩ thể hiện không được để trống")
    @Size(max = 300, message = "Nghệ sĩ thể hiện không vượt quá 300 ký tự")
    @Pattern(regexp = "^[^@;,.=\\-+\\\\/\\[\\]{}()!#$%^&*?<>|`~]*$", message = "Nghệ sĩ thể hiện không được chứa ký tự đặc biệt")
    @Column(name = "ten_ca_si")
    private String tenCaSi;

    @NotBlank(message = "Thể loại nhạc không được để trống")
    @Size(max = 1000, message = "Thể loại nhạc không vượt quá 1000 ký tự")
    @Pattern(regexp = "^[^@;.=\\-+\\\\/\\[\\]{}()!#$%^&*?<>|`~]*$|^[^@;.=\\-+\\\\/\\[\\]{}()!#$%^&*?<>|`~,]*,[^@;.=\\-+\\\\/\\[\\]{}()!#$%^&*?<>|`~,]*$", message = "Thể loại nhạc chỉ được phép chứa dấu phẩy ngoài chữ và số")
    @Column(name = "the_loai_nhac")
    private String theLoaiNhac;


    public Music() {
    }

    public Music(Long id, String tenCaSi, String theLoaiNhac, String tenBaiHat) {
        this.id = id;
        this.tenCaSi = tenCaSi;
        this.theLoaiNhac = theLoaiNhac;
        this.tenBaiHat = tenBaiHat;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTenCaSi() {
        return tenCaSi;
    }

    public void setTenCaSi(String tenCaSi) {
        this.tenCaSi = tenCaSi;
    }

    public String getTheLoaiNhac() {
        return theLoaiNhac;
    }

    public void setTheLoaiNhac(String theLoaiNhac) {
        this.theLoaiNhac = theLoaiNhac;
    }

    public String getTenBaiHat() {
        return tenBaiHat;
    }

    public void setTenBaiHat(String tenBaiHat) {
        this.tenBaiHat = tenBaiHat;
    }

    @Override
    public String toString() {
        return "Music{" +
                "id=" + id +
                ", tenCaSi='" + tenCaSi + '\'' +
                ", theLoaiNhac='" + theLoaiNhac + '\'' +
                ", tenBaiHat='" + tenBaiHat + '\'' +
                ", linkBaiHat='" + '\'' +
                '}';
    }
}
