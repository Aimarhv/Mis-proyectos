
# pisua kg-tan eta altuera metrotan eskatu
pisua = float(input("Idatzi zure pisua (kg): ").replace(",", "."))
altuera = float(input("Idatzi zure altuera (m): ").replace(",", "."))

# formula: pisua / altuera berbi (** berreketa da python-en)
imc = pisua / (altuera ** 2)

# round jarri dut bi hamartar bakarrik ateratzeko
print("Zure gorputz-masaren indizea (IMC):", round(imc, 2))