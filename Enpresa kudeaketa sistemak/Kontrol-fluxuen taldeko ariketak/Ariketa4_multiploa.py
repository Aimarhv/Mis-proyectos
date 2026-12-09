
# bi zenbaki oso eskatzen ditut (int osoak direlako)
zenbaki1 = int(input("Sartu lehen zenbaki osoa: "))
zenbaki2 = int(input("Sartu bigarren zenbaki osoa: "))


# lehenengo zein den handiena begiratzen dut
if zenbaki1 > zenbaki2:
    # zenbaki1 da handiena, beraz zenbaki2-rekin zatitzen dut
    # hondarra (%) 0 bada multiploa da
    if zenbaki1 % zenbaki2 == 0:
        print("Zenbaki handiena txikienaren multiploa da")
    else:
        print("Zenbaki handiena ez da txikienaren multiploa")
else:
    # bestela zenbaki2 da handiena (edo berdinak dira)
    # orduan alderantziz egiten dut, zenbaki2 % zenbaki1
    if zenbaki2 % zenbaki1 == 0:
        print("Zenbaki handiena txikienaren multiploa da")
    else:
        print("Zenbaki handiena ez da txikienaren multiploa")