zenbakia = int(input("Sartu 1 baino handiagoa den zenbaki oso bat: "))

# Lehenik 2 zatitzailearekin zatiketa guztiak egin
zatitzailea = 2
while zenbakia % zatitzailea == 0:
    print(zatitzailea)
    zenbakia //= zatitzailea

# Ondoren zenbaki bakoitiak soilik probatu, zatitzailea^2 <= zenbakia den bitartean
zatitzailea = 3
while zatitzailea * zatitzailea <= zenbakia:
    while zenbakia % zatitzailea == 0:
        print(zatitzailea)
        zenbakia //= zatitzailea
    zatitzailea += 2

# 1 baino handiagoa den hondarren bat geratzen bada, bera ere faktore lehena da
if zenbakia > 1:
    print(zenbakia)