package com.example.thongtincanhan;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.util.ArrayList;
import java.util.List;

import androidx.activity.EdgeToEdge;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    // Khai bao cac view tu xml
    private TextInputLayout tilHoTen, tilCMND;
    private TextInputEditText edtHoTen, edtCMND;
    private RadioGroup rgBangCap;
    private RadioButton rbTrungCap, rbCaoDang, rbDaiHoc;
    private CheckBox chkDocSach, chkNgheNhac, chkXemPhim;
    private TextInputEditText edtThongTinBoSung;
    private Button btnGuiThongTin;
    private TextView tvKetQua;
    private MaterialCardView cardKetQua;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Ánh xạ các view từ xml vào java
        tilHoTen = findViewById(R.id.tilHoTen);
        edtHoTen = findViewById(R.id.edtHoTen);
        tilCMND = findViewById(R.id.tilCMND);
        edtCMND = findViewById(R.id.edtCMND);
        rgBangCap = findViewById(R.id.rgBangCap);
        rbTrungCap = findViewById(R.id.rbTrungCap);
        rbCaoDang = findViewById(R.id.rbCaoDang);
        rbDaiHoc = findViewById(R.id.rbDaiHoc);
        chkDocSach = findViewById(R.id.chkDocSach);
        chkNgheNhac = findViewById(R.id.chkNgheNhac);
        chkXemPhim = findViewById(R.id.chkXemPhim);
        edtThongTinBoSung = findViewById(R.id.edtThongTinBoSung);
        btnGuiThongTin = findViewById(R.id.btnGuiThongTin);
        tvKetQua = findViewById(R.id.tvKetQua);
        cardKetQua = findViewById(R.id.cardKetQua);

        // Gán sự kiện onClick cho btn GuiThongTin
        btnGuiThongTin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (xacthucThongTin()) {
                    hienThiThongTin();
                    cardKetQua.setVisibility(View.VISIBLE);
                } else {
                    cardKetQua.setVisibility(View.GONE);
                }
            }
        });
    }

    /**
     * Hàm kiểm tra hợp lệ dữ liệu
     * @return true nếu hợp lệ, ngược lại false
     */
    private boolean xacthucThongTin() {
        boolean hople = true;

        // Kiểm tra họ tên
        if (edtHoTen.getText().toString().trim().isEmpty()) {
            tilHoTen.setError("Vui lòng nhập họ tên");
            hople = false;
        } else {
            tilHoTen.setError(null);
        }

        // Kiểm tra cccd
        String cmnd = edtCMND.getText().toString().trim();
        if (cmnd.isEmpty()) {
            tilCMND.setError("Vui lòng nhập CMND");
            hople = false;
        } else if (cmnd.length() != 9 && cmnd.length() != 12) {
            tilCMND.setError("CMND/CCCD phải là 9 hoặc 12 số");
            hople = false;
        } else {
            tilCMND.setError(null);
        }

        // Kiểm tra sơ thích
        if (!chkDocSach.isChecked() && !chkNgheNhac.isChecked() && !chkXemPhim.isChecked()) {
            Toast.makeText(MainActivity.this, "Vui lòng chọn ít nhất 1 sở thích", Toast.LENGTH_SHORT).show();
            hople = false;
        }
        return hople;
    }

    /**
     * Lụm thông tin và hiển thị ra
     */
    private void hienThiThongTin() {
        // Lay thong tin tu cac view
        String hoTen = edtHoTen.getText().toString().trim();
        String cmnd = edtCMND.getText().toString().trim();
        String thongTinBoSung = edtThongTinBoSung.getText().toString().trim();

        // Lay thong tin bang cap
        String bangcap = "";
        int chon_Id = rgBangCap.getCheckedRadioButtonId();
        if (chon_Id != -1) {
            RadioButton chon_RadioBtn = findViewById(chon_Id);
            bangcap = chon_RadioBtn.getText().toString();
        }

        // Lay thong tin so thich
        List<String> soThichList = new ArrayList<>();
        if (chkDocSach.isChecked()) {
            soThichList.add(chkDocSach.getText().toString());
        }
        if (chkNgheNhac.isChecked()) {
            soThichList.add(chkNgheNhac.getText().toString());
        }
        if (chkXemPhim.isChecked()) {
            soThichList.add(chkXemPhim.getText().toString());
        }
        String soThich = soThichList.isEmpty() ? "Không có sở thích" : String.join(", ", soThichList);

        // Hien thi ket qua
        String ketqua =
                "-----------------------------------------------\n"
                + "👤 Họ tên: " + hoTen + "\n"
                + "\n" + "\uD83E\uDEAA CMND/CCCD: " + cmnd + "\n"
                + "\n" + "🎓 Bằng cấp: " + bangcap + "\n"
                + "\n" + "✨ Sở thích: " + soThich + "\n"
                + "\n" + "➕ Thông tin bổ sung: " + thongTinBoSung + "\n"
                + "----------------------------------------------\n";
        tvKetQua.setText(ketqua);
    }
}