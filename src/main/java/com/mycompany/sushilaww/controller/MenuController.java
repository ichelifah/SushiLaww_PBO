
package com.mycompany.sushilaww.controller;

import com.mycompany.sushilaww.model.Menu;
import com.mycompany.sushilaww.model.SushiLawwData;

/**
 * Controller untuk mengelola data menu restoran.
 */
public class MenuController {

    /**
     * Menambahkan menu baru ke daftar menu.
     *
     * @param menu menu yang akan ditambahkan
     */
    public void tambahMenu(Menu menu) {
        SushiLawwData.daftarMenu.add(menu);
    }

    /**
     * Menghapus menu dari daftar menu.
     *
     * @param menu menu yang akan dihapus
     * @return true jika menu berhasil dihapus
     */
    public boolean hapusMenu(Menu menu) {
        return SushiLawwData.daftarMenu.remove(menu);
    }
}
