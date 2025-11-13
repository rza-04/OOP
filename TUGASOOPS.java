package OOP;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class MataKuliah {
	String kode_mk;
	String nama_mk;
	int sks;

	MataKuliah(String kode_mk, String nama_mk, int sks) {
		this.kode_mk = kode_mk;
		this.nama_mk = nama_mk;
		this.sks = sks;
	}

	@Override
	public String toString() {
		return kode_mk + " - " + nama_mk + " (" + sks + " SKS)";
	}
}

class Mahasiswa {
	String nim;
	String nama;
	List<MataKuliah> daftar_mk = new ArrayList<>();
	int total_sks = 0;
	String ttd_kps;

	Mahasiswa(String nim, String nama) {
		this.nim = nim;
		this.nama = nama;
		// simple generated signature for KPS (example: KPS_<last4nim>)
		if (nim != null && nim.length() >= 4) {
			this.ttd_kps = "KPS_" + nim.substring(nim.length() - 4);
		} else {
			this.ttd_kps = "KPS_" + nama.replaceAll("\\s+", "_");
		}
	}

	boolean tambah_mk(MataKuliah mk) {
		if (mk == null) return false;
		if (mk.sks <= 0) {
			System.out.println("SKS tidak valid.");
			return false;
		}
		if (this.total_sks + mk.sks > 24) {
			System.out.println("Tidak bisa menambahkan " + mk.nama_mk + ", melebihi batas 24 SKS.");
			return false;
		}
		this.daftar_mk.add(mk);
		this.total_sks += mk.sks;
		return true;
	}

	void cetak_krs() {
		System.out.println("===== KARTU RENCANA STUDI (KRS) =====");
		System.out.println("NIM : " + nim);
		System.out.println("Nama: " + nama);
		System.out.println();
		System.out.println("Daftar Mata Kuliah:");
		if (daftar_mk.isEmpty()) {
			System.out.println("(Belum ada mata kuliah yang diambil)");
		} else {
			System.out.printf("%-10s %-30s %s%n", "Kode", "Nama Mata Kuliah", "SKS");
			for (MataKuliah mk : daftar_mk) {
				System.out.printf("%-10s %-30s %d%n", mk.kode_mk, mk.nama_mk, mk.sks);
			}
		}
		System.out.println();
		System.out.println("Total SKS: " + total_sks);
		System.out.println();
		System.out.println("Mengetahui,");
		System.out.println("Ketua Program Studi (KPS)");
		System.out.println();
		System.out.println(ttd_kps);
		System.out.println("======================================");
	}
}

public class TUGASOOPS {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		try {
			System.out.print("Masukkan NIM: ");
			String nim = in.nextLine().trim();
			System.out.print("Masukkan Nama: ");
			String nama = in.nextLine().trim();

			Mahasiswa mhs = new Mahasiswa(nim, nama);

			while (true) {
				System.out.println();
				System.out.print("Masukkan Kode MK (atau ketik 'selesai' untuk keluar): ");
				String kode = in.nextLine().trim();
				if (kode.equalsIgnoreCase("selesai")) break;
				System.out.print("Masukkan Nama MK: ");
				String namaMk = in.nextLine().trim();
				System.out.print("Masukkan SKS: ");
				String sksLine = in.nextLine().trim();
				int sks;
				try {
					sks = Integer.parseInt(sksLine);
				} catch (NumberFormatException e) {
					System.out.println("Input SKS tidak valid. Coba lagi.");
					continue;
				}

				MataKuliah mk = new MataKuliah(kode, namaMk, sks);
				boolean added = mhs.tambah_mk(mk);
				if (!added) {
					// if adding fails because of SKS limit, ask user whether to continue
					if (mhs.total_sks >= 24) {
						System.out.println("Total SKS sudah mencapai batas 24 SKS. Proses pengisian berhenti.");
						break;
					}
				}

				System.out.print("Tambah mata kuliah lagi? (y/n): ");
				String lagi = in.nextLine().trim();
				if (!lagi.equalsIgnoreCase("y") && !lagi.equalsIgnoreCase("yes")) {
					break;
				}
			}

			System.out.println();
			mhs.cetak_krs();
		} finally {
			in.close();
		}
	}
}
