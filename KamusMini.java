import java.awt.*;
import java.util.HashMap;
import javax.swing.*;

public class KamusMini extends JFrame {
    // Format: inggris=indonesia, dipisah dengan titik koma
    private static final String DATA =
        "apple=apel;banana=pisang;orange=jeruk;mango=mangga;grape=anggur;watermelon=semangka;pineapple=nanas;coconut=kelapa;rice=nasi;bread=roti;"
      + "water=air;milk=susu;coffee=kopi;tea=teh;sugar=gula;salt=garam;egg=telur;meat=daging;fish=ikan;chicken=ayam;"
      + "cat=kucing;dog=anjing;bird=burung;cow=sapi;goat=kambing;horse=kuda;elephant=gajah;tiger=harimau;lion=singa;snake=ular;"
      + "house=rumah;door=pintu;window=jendela;table=meja;chair=kursi;bed=tempat tidur;kitchen=dapur;bathroom=kamar mandi;roof=atap;floor=lantai;"
      + "school=sekolah;teacher=guru;student=murid;book=buku;pen=pulpen;pencil=pensil;paper=kertas;bag=tas;class=kelas;lesson=pelajaran;"
      + "father=ayah;mother=ibu;child=anak;brother=saudara laki-laki;sister=saudara perempuan;friend=teman;family=keluarga;grandfather=kakek;grandmother=nenek;baby=bayi;"
      + "head=kepala;hair=rambut;eye=mata;ear=telinga;nose=hidung;mouth=mulut;tooth=gigi;hand=tangan;foot=kaki;heart=jantung;"
      + "eat=makan;drink=minum;sleep=tidur;run=lari;walk=berjalan;read=membaca;write=menulis;speak=berbicara;listen=mendengarkan;study=belajar;"
      + "big=besar;small=kecil;hot=panas;cold=dingin;new=baru;old=tua;good=baik;bad=buruk;happy=senang;sad=sedih;"
      + "sun=matahari;moon=bulan;star=bintang;sky=langit;rain=hujan;wind=angin;sea=laut;mountain=gunung;river=sungai;tree=pohon;"
      + "flower=bunga;leaf=daun;road=jalan;city=kota;village=desa;market=pasar;money=uang;time=waktu;day=hari;night=malam";

    private final HashMap<String, String> kamus = new HashMap<>();
    private final JTextField inputKata = new JTextField(15);
    private final JTextField hasil = new JTextField(15);

    // Exception buatan sendiri untuk kata yang tidak ditemukan
    static class KataTidakAdaException extends Exception {
        KataTidakAdaException() {
            super("Kata tidak ada di kamus");
        }
    }

    public KamusMini() {
        super("Kamus Mini");
        isiKamus();

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(8, 8, 8, 8);
        c.anchor = GridBagConstraints.WEST;

        JLabel judul = new JLabel("Kamus Mini");
        judul.setFont(new Font("SansSerif", Font.BOLD, 20));
        c.gridx = 0; c.gridy = 0; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        panel.add(judul, c);

        c.gridwidth = 1; c.anchor = GridBagConstraints.WEST;
        c.gridy = 1; panel.add(new JLabel("Kata"), c);
        c.gridx = 1; panel.add(inputKata, c);
        c.gridx = 0; c.gridy = 2; panel.add(new JLabel("Terjemahan"), c);
        c.gridx = 1; hasil.setEditable(false); panel.add(hasil, c);

        JButton tombol = new JButton("Terjemahkan");
        c.gridy = 3; panel.add(tombol, c);

        c.gridx = 0; c.gridy = 4; c.gridwidth = 2; c.anchor = GridBagConstraints.CENTER;
        panel.add(new JLabel("Inggris - Indonesia (" + kamus.size() + " kata)"), c);

        tombol.addActionListener(e -> terjemahkan());
        inputKata.addActionListener(e -> terjemahkan()); // tombol Enter

        add(panel);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void isiKamus() {
        for (String pasangan : DATA.split(";")) {
            String[] p = pasangan.split("=");
            kamus.put(p[0], p[1]);
        }
    }

    private String cari(String kata) throws KataTidakAdaException {
        String arti = kamus.get(kata.trim().toLowerCase());
        if (arti == null) {
            throw new KataTidakAdaException();
        }
        return arti;
    }

    private void terjemahkan() {
        if (inputKata.getText().trim().isEmpty()) {
            hasil.setText("");
            JOptionPane.showMessageDialog(this, "Masukkan kata terlebih dahulu",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            hasil.setText(cari(inputKata.getText()));
        } catch (KataTidakAdaException ex) {
            hasil.setText("");
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new KamusMini().setVisible(true));
    }
}
