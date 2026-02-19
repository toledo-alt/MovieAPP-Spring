package br.com.toledo_alt.watchfy;

import br.com.toledo_alt.watchfy.Model.DadosSerie;
import br.com.toledo_alt.watchfy.Service.ConsumoApi;
import br.com.toledo_alt.watchfy.Service.ConverteDados;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WatchfyApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(WatchfyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

		ConsumoApi consumoApi = new ConsumoApi();
		var json = consumoApi.ConsumirApi("https://www.omdbapi.com/?t=Mr+Robot&apikey=2aa4271");
		System.out.println(json);

		ConverteDados coversor = new ConverteDados();
		DadosSerie dados;
        dados = coversor.obterdados(json,DadosSerie.class);
        System.out.println(dados);
	}
}
