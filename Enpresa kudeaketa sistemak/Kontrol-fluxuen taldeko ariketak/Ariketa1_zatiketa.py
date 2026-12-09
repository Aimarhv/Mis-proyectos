
# bi zenbaki oso eskatu (int erabiltzen dut osoak direlako)
zatikizuna = int(input("Idatzi zatikizuna: "))
zatitzailea = int(input("Idatzi zatitzailea: "))

# hobekuntza: zeroz ezin da zatitu, beraz lehenengo hori begiratzen dut
if zatitzailea == 0:
    print("Errorea: ezin da zeroz zatitu.")
else:
    # // zatidura osoa ematen du eta % hondarra
    zatidura = zatikizuna // zatitzailea
    hondarra = zatikizuna % zatitzailea
    print(zatikizuna, "/", zatitzailea, "=", zatikizuna / zatitzailea)
    # hondarra 0 bada zatiketa zehatza da
    if hondarra == 0:
        print("Zatiketa zehatza da.")
    else:
        print("Zatiketa ez da zehatza. Zatidura:", zatidura, "eta hondarra:", hondarra)