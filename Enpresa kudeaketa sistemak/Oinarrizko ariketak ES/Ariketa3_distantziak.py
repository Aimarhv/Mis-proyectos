
# 1 oin = 12 hazbete eta 1 hazbete = 2.54 cm
HAZBETE_OINEKO = 12
CM_HAZBETEKO = 2.54

# bi distantziak eskatu
oinak = float(input("Idatzi distantzia oinetan: ").replace(",", "."))
hazbeteak = float(input("Idatzi distantzia hazbetetan: ").replace(",", "."))

# oinak: lehenengo hazbetetara pasa (x12) eta gero cm-tara (x2.54)
oinak_cm = oinak * HAZBETE_OINEKO * CM_HAZBETEKO
# hazbeteak zuzenean x2.54
hazbeteak_cm = hazbeteak * CM_HAZBETEKO


print(oinak, "oin =", round(oinak_cm, 2), "cm")
print(hazbeteak, "hazbete =", round(hazbeteak_cm, 2), "cm")
# biak batuta ere jarri dut
print("Guztira:", round(oinak_cm + hazbeteak_cm, 2), "cm")