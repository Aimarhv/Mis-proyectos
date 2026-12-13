using System;

// Prozesu semea: ausazko zenbakiak sortzen ditu
class Ausazkoa
{
    // Zenbaki ausazkoen tartea: 0tik 10era (biak barne)
    const int MINIMOA = 0;
    const int MAXIMOA = 10;

    static void Main(string[] args)
    {
        Random sortzailea = new Random();

        // Aitak lerro bat bidaltzen duen bakoitzean, zenbaki bat itzuli behar da
        string eskaera = Console.ReadLine();
        while (eskaera != null)
        {
            // Next-en goiko muga ez da barne hartzen, horregatik MAXIMOA + 1
            int emaitza = sortzailea.Next(MINIMOA, MAXIMOA + 1);

            // Zenbakia stdout-era idatzi eta berehala flush egin,
            // aitak bufferrean itxaron gabe jaso dezan
            Console.Out.WriteLine(emaitza);
            Console.Out.Flush();

            // Hurrengo eskaera irakurri (null = aitak sarrera itxi du)
            eskaera = Console.ReadLine();
        }
    }
}
