/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modul;

import java.util.ArrayList;

public interface CRUDLaundry_Akhir {
    void simpan(Laundry_Akhir laundry);
    void ubah(Laundry_Akhir laundry);
    void hapus(int idTransaksi);
    Laundry_Akhir cari(int idTransaksi);
    ArrayList<Laundry_Akhir> tampilSemua();
}
