# Sistemi për raportimin e problemeve komunale

Projekt fillestar me Spring MVC, Thymeleaf dhe MySQL.

## Funksionaliteti aktual

- Regjistrimi i një raporti me titull, përshkrim, kategori dhe lokacion.
- Validimi i fushave të formularit.
- Shfaqja e raporteve nga më i riu te më i vjetri.
- Statusi fillestar i çdo raporti është "Pranuar".
- Hyrja e administratorit dhe ndryshimi i statusit nuk janë përfshirë ende.

## Kërkesat

- Java 21 ose më e re.

## Nisja

Projekti përdor H2 si databazë lokale. Nga dosja e projektit:

```powershell
.\mvnw.cmd spring-boot:run
```

Hap `http://localhost:8080/raportet`. Hibernate i krijon dhe i përditëson tabelat gjatë zhvillimit (`ddl-auto=update`); kjo skemë është për prototip, jo për deploy në prodhim.

Për testet, ekzekuto:

```powershell
.\mvnw.cmd test
```
