
PI = 3.141592

print("Zeren azalera kalkulatu nahi duzu?")
print("1. Triangelua")
print("2. Zirkulua")

aukera = input("Aukeratu (1 edo 2): ")

if aukera == "1":
    oinarria = float(input("Idatzi oinarria: ").replace(",", "."))
    altuera = float(input("Idatzi altuera: ").replace(",", "."))
    # triangelua: oinarria bider altuera zati 2
    azalera = oinarria * altuera / 2
    print("Triangeluaren azalera:", round(azalera, 2))
elif aukera == "2":
    erradioa = float(input("Idatzi erradioa: ").replace(",", "."))
    # zirkulua: pi bider erradioa ber 2
    azalera = PI * erradioa ** 2
    print("Zirkuluaren azalera:", round(azalera, 2))
else:
    # beste zerbait idazten badu
    print("Aukera hori ez da zuzena.")