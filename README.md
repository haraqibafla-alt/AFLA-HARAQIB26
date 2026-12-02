# AFLA-HARAQIB26
Latar Belakang
Rangkaian listrik merupakan salah satu materi dasar dalam bidang Teknik Elektro yang mempelajari hubungan antara komponen-komponen listrik dalam suatu sistem. Dalam penerapannya, terdapat beberapa jenis rangkaian listrik, di antaranya rangkaian seri dan rangkaian paralel. Kedua rangkaian tersebut memiliki karakteristik yang berbeda dalam pembagian arus, tegangan, dan hambatan listrik.

Rangkaian seri merupakan rangkaian listrik yang komponen-komponennya disusun secara berurutan dalam satu jalur sehingga arus yang mengalir pada setiap komponen memiliki nilai yang sama. Sementara itu, rangkaian paralel merupakan rangkaian listrik yang komponen-komponennya disusun dalam beberapa cabang sehingga tegangan pada setiap cabang memiliki nilai yang sama.

Namun, perhitungan hambatan total, kuat arus, tegangan, dan daya listrik pada rangkaian seri maupun paralel masih sering mengalami kesulitan, terutama ketika terdapat beberapa hambatan dengan nilai yang berbeda. Oleh karena itu, diperlukan sebuah program yang dapat membantu melakukan perhitungan rangkaian listrik secara mudah, cepat, dan praktis.

Berdasarkan permasalahan tersebut, dibuatlah program Analisis Rangkaian Seri Paralel menggunakan bahasa pemrograman Java. Program ini dirancang untuk membantu pengguna melakukan dua jenis analisis rangkaian listrik, yaitu rangkaian seri dan rangkaian paralel. Perhitungan yang dilakukan meliputi hambatan total, kuat arus total, tegangan pada setiap hambatan, arus pada setiap cabang, serta daya listrik total.

Program ini dilengkapi dengan menu interaktif yang memungkinkan pengguna memilih jenis rangkaian sesuai kebutuhan. Selain itu, terdapat fitur validasi input untuk memastikan nilai tegangan dan hambatan yang dimasukkan sesuai dengan ketentuan perhitungan serta tidak bernilai negatif atau nol.


ALGORITMA
ANALISIS RANGKAIAN SERI PARALEL

1. Algoritma Program Utama
1.	Mulai.
2.	Inisialisasi Scanner untuk menerima input pengguna.
3.	Tampilkan judul dan menu utama program.
4.	Masukkan pilihan menu dari 1 sampai 4.
5.	Periksa apakah input berupa bilangan bulat.
6.	Jika input bukan angka, tampilkan pesan kesalahan dan minta pengguna memasukkan pilihan kembali.
7.	Jika input berupa angka, proses pilihan menggunakan percabangan:
o	Pilihan 1: Analisis rangkaian seri.
o	Pilihan 2: Analisis rangkaian paralel.
o	Pilihan 3: Menampilkan informasi program.
o	Pilihan 4: Keluar dari program.
o	Pilihan lainnya: Tampilkan pesan pilihan tidak tersedia.
8.	Jika pilihan bukan 4, tampilkan perintah untuk menekan ENTER.
9.	Kembali ke menu utama.
10.	Ulangi proses sampai pengguna memilih menu 4.
11.	Selesai.

2. Algoritma Analisis Rangkaian Seri (Menu 1)
1.	Mulai.
2.	Masukkan nilai tegangan sumber (V).
3.	Masukkan jumlah hambatan yang digunakan.
4.	Masukkan nilai setiap hambatan (R1, R2, R3, dan seterusnya).
5.	Validasi seluruh input agar berupa angka dan bernilai positif.
6.	Hitung hambatan total menggunakan rumus jumlah seluruh hambatan.
7.	Hitung kuat arus total menggunakan hukum Ohm.
8.	Hitung tegangan pada setiap hambatan.
9.	Hitung daya listrik total.
10.	Tampilkan hasil perhitungan berupa:
o	Hambatan total.
o	Kuat arus total.
o	Tegangan setiap hambatan.
o	Daya listrik total.
11.	Kembali ke menu utama.
12.	Selesai.

3. Algoritma Analisis Rangkaian Paralel (Menu 2)
1.	Mulai.
2.	Masukkan nilai tegangan sumber (V).
3.	Masukkan jumlah hambatan yang digunakan.
4.	Masukkan nilai setiap hambatan (R1, R2, R3, dan seterusnya).
5.	Validasi seluruh input agar berupa angka dan bernilai positif.
6.	Hitung hambatan total menggunakan rumus kebalikan jumlah kebalikan setiap hambatan.
7.	Hitung kuat arus total menggunakan hukum Ohm.
8.	Hitung kuat arus pada setiap cabang.
9.	Hitung daya listrik total.
10.	Tampilkan hasil perhitungan berupa:
o	Hambatan total.
o	Kuat arus total.
o	Tegangan setiap cabang.
o	Arus setiap cabang.
o	Daya listrik total.
11.	Kembali ke menu utama.
12.	Selesai.

4. Algoritma Informasi Program (Menu 3)
1.	Mulai.
2.	Tampilkan nama program.
3.	Tampilkan bahasa pemrograman yang digunakan.
4.	Tampilkan tujuan pembuatan program.
5.	Tampilkan daftar fitur program.
6.	Tampilkan rumus-rumus rangkaian seri dan paralel.
7.	Kembali ke menu utama.
8.	Selesai.

5. Algoritma Keluar (Menu 4)
1.	Mulai.
2.	Tampilkan pesan terima kasih.
3.	Tutup Scanner.
4.	Selesai.



FLOWCHART

<img width="847" height="1262" alt="image" src="https://github.com/user-attachments/assets/889d2f6d-6578-419f-9d11-3480b9e7556b" />



