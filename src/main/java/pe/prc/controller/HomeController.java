package pe.prc.controller;

import java.text.ParseException;
import java.time.Duration;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Random;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.util.WebUtils;

import pe.prc.entity.HistorialEntity;
import pe.prc.entity.PalabraEntity;
import pe.prc.entity.ValidacionEntity;
import pe.prc.service.HistorialService;
import pe.prc.service.PalabraService;
import pe.prc.service.ValidacionService;

@Controller
public class HomeController {

	@Autowired
	private PalabraService palabraService;
	@Autowired
	private ValidacionService validacionService;
	@Autowired
	private HistorialService historialService;

	@RequestMapping(value = "/", method = RequestMethod.GET)
	public String iniciar(Model model) {
		model.addAttribute("palabraEntity", new PalabraEntity());
		model.addAttribute("listaPalabras", palabraService.findAll());
		return "index";
	}

	@RequestMapping(value = "/registrar", method = RequestMethod.POST)
	public String registrarPalabra(Model model, PalabraEntity palabraEntity) {
		palabraService.insert(palabraEntity);
		validacionService.deleteAll();
		return "redirect:/";
	}

	@RequestMapping(value = "/editar", method = RequestMethod.POST)
	public String editarPalabra(Model model, PalabraEntity palabraEntity) {
		palabraService.insert(palabraEntity);
		validacionService.deleteAll();
		return "redirect:/";
	}

	@RequestMapping(value = "/eliminar/{palabraId}", method = RequestMethod.GET)
	public String eliminarPalabra(Model model, @PathVariable(name = "palabraId") Integer palabraId) {
		palabraService.delete(palabraId);
		validacionService.deleteAll();
		return "redirect:/";
	}
	
	@RequestMapping(value = "/empezar-ln", method = RequestMethod.GET)
	public String empezarPracticaLN(Model model) {
		validacionService.deleteAll();
		ArrayList<PalabraEntity> palabraEntities = (ArrayList<PalabraEntity>) palabraService.findAll();
		model.addAttribute("par", "parametro");
		model.addAttribute("historial", historialService.findByTipoPractica("ln"));
		model.addAttribute("contadorTotal", palabraEntities.size());
		return "practica_ln";
	}
	
	@RequestMapping(value = "/empezar-la", method = RequestMethod.GET)
	public String empezarPracticaLA(Model model) {
		validacionService.deleteAll();
		ArrayList<PalabraEntity> palabraEntities = (ArrayList<PalabraEntity>) palabraService.findAll();
		model.addAttribute("par", "parametro");
		model.addAttribute("historial", historialService.findByTipoPractica("la"));
		model.addAttribute("contadorTotal", palabraEntities.size());
		return "practica_la";
	}

	@RequestMapping(value = "/practicar-ln", method = RequestMethod.GET)
	public String practicarLN(Model model, HttpServletResponse response, HttpServletRequest request)
			throws ParseException {
		ArrayList<PalabraEntity> palabraEntities = (ArrayList<PalabraEntity>) palabraService.findAll();
		ArrayList<ValidacionEntity> validacionEntities = (ArrayList<ValidacionEntity>) validacionService.findAll();
		Random random = new Random();
		PalabraEntity palabraEntity = new PalabraEntity();
		Integer contadorTotal = palabraEntities.size();

		if (validacionEntities.size() == 0) {
			palabraEntity = palabraEntities.get(random.nextInt(palabraEntities.size()));
			response.addCookie(new Cookie("hourStart", LocalTime.now().toString()));
		} else if (palabraEntities.size() == validacionEntities.size()) {
			palabraEntity = null;
			Integer contadorCorrectos = 0, contadorIncorrectos = 0;
			for (ValidacionEntity entity : validacionEntities) {
				if (entity.getEstado() == true) {
					contadorCorrectos++;
				} else {
					contadorIncorrectos++;
				}
			}
			Double porcentaje = (double) Math.round((contadorCorrectos * 100) / (validacionEntities.size()) * 100)
					/ 100d;
			Cookie horaInicio = WebUtils.getCookie(request, "hourStart");

			if (horaInicio != null) {
				LocalTime horaInicial = LocalTime.parse(horaInicio.getValue());
				LocalTime horaFinal = LocalTime.now();
				Integer tiempoTotal = (int) Duration.between(horaInicial, horaFinal).getSeconds();

				String segundos = "" + tiempoTotal % 60;
				String minutos = "" + (tiempoTotal / 60) % 60;
				String horas = "" + (tiempoTotal / 60) / 60;
				if (Integer.parseInt(horas) < 10) {
					horas = "0" + horas;
				}
				if (Integer.parseInt(minutos) < 10) {
					minutos = "0" + minutos;
				}
				if (Integer.parseInt(segundos) < 10) {
					segundos = "0" + segundos;
				}
				historialService.insert(new HistorialEntity(horas + ":" + minutos + ":" + segundos, contadorCorrectos,
						contadorIncorrectos, porcentaje, "ln"));
				horaInicio = new Cookie("hourStart", null);
				horaInicio.setMaxAge(0);
				response.addCookie(horaInicio);
			}

			model.addAttribute("contadorCorrectos", contadorCorrectos);
			model.addAttribute("contadorIncorrectos", contadorIncorrectos);
			model.addAttribute("porcentaje", porcentaje);
			model.addAttribute("historial", historialService.findByTipoPractica("ln"));
		} else {
			for (ValidacionEntity entity : validacionEntities) {
				palabraEntities.remove(entity.getPalabra());
			}
			palabraEntity = palabraEntities.get(random.nextInt(palabraEntities.size()));
		}

		model.addAttribute("contadorTotal", contadorTotal);
		model.addAttribute("contadorRestante", palabraEntities.size());
		model.addAttribute("palabra", palabraEntity);
		model.addAttribute("palabraEntity", new PalabraEntity());
		model.addAttribute("listaValidaciones", validacionEntities);
		return "practica_ln";
	}

	@RequestMapping(value = "/practicar-la", method = RequestMethod.GET)
	public String practicarLA(Model model, HttpServletResponse response, HttpServletRequest request)
			throws ParseException {
		ArrayList<PalabraEntity> palabraEntities = (ArrayList<PalabraEntity>) palabraService.findAll();
		ArrayList<ValidacionEntity> validacionEntities = (ArrayList<ValidacionEntity>) validacionService.findAll();
		Random random = new Random();
		PalabraEntity palabraEntity = new PalabraEntity();
		Integer contadorTotal = palabraEntities.size();

		if (validacionEntities.size() == 0) {
			palabraEntity = palabraEntities.get(random.nextInt(palabraEntities.size()));
			response.addCookie(new Cookie("hourStart", LocalTime.now().toString()));
		} else if (palabraEntities.size() == validacionEntities.size()) {
			palabraEntity = null;
			Integer contadorCorrectos = 0, contadorIncorrectos = 0;
			for (ValidacionEntity entity : validacionEntities) {
				if (entity.getEstado() == true) {
					contadorCorrectos++;
				} else {
					contadorIncorrectos++;
				}
			}
			Double porcentaje = (double) Math.round((contadorCorrectos * 100) / (validacionEntities.size()) * 100)
					/ 100d;
			Cookie horaInicio = WebUtils.getCookie(request, "hourStart");

			if (horaInicio != null) {
				LocalTime horaInicial = LocalTime.parse(horaInicio.getValue());
				LocalTime horaFinal = LocalTime.now();
				Integer tiempoTotal = (int) Duration.between(horaInicial, horaFinal).getSeconds();

				String segundos = "" + tiempoTotal % 60;
				String minutos = "" + (tiempoTotal / 60) % 60;
				String horas = "" + (tiempoTotal / 60) / 60;
				if (Integer.parseInt(horas) < 10) {
					horas = "0" + horas;
				}
				if (Integer.parseInt(minutos) < 10) {
					minutos = "0" + minutos;
				}
				if (Integer.parseInt(segundos) < 10) {
					segundos = "0" + segundos;
				}
				historialService.insert(new HistorialEntity(horas + ":" + minutos + ":" + segundos, contadorCorrectos,
						contadorIncorrectos, porcentaje, "la"));
				horaInicio = new Cookie("hourStart", null);
				horaInicio.setMaxAge(0);
				response.addCookie(horaInicio);
			}

			model.addAttribute("contadorCorrectos", contadorCorrectos);
			model.addAttribute("contadorIncorrectos", contadorIncorrectos);
			model.addAttribute("porcentaje", porcentaje);
			model.addAttribute("historial", historialService.findByTipoPractica("la"));
		} else {
			for (ValidacionEntity entity : validacionEntities) {
				palabraEntities.remove(entity.getPalabra());
			}
			palabraEntity = palabraEntities.get(random.nextInt(palabraEntities.size()));
		}

		model.addAttribute("contadorTotal", contadorTotal);
		model.addAttribute("contadorRestante", palabraEntities.size());
		model.addAttribute("palabra", palabraEntity);
		model.addAttribute("palabraEntity", new PalabraEntity());
		model.addAttribute("listaValidaciones", validacionEntities);
		return "practica_la";
	}

	@RequestMapping(value = "/continuar-ln", method = RequestMethod.POST)
	public String continuarLN(Model model, PalabraEntity palabraEntity) {

		PalabraEntity palabraBd = palabraService.findById(palabraEntity.getPalabraId());
		ValidacionEntity validacionEntity = new ValidacionEntity();
		validacionEntity.setPalabra(palabraBd);
		validacionEntity.setTraduccion(palabraEntity.getTraduccion());

		if (palabraBd.getTraduccion().equalsIgnoreCase(palabraEntity.getTraduccion())) {
			validacionEntity.setEstado(true);
		} else {
			validacionEntity.setEstado(false);
		}

		validacionService.insert(validacionEntity);
		return "redirect:/practicar-ln";
	}

	@RequestMapping(value = "/continuar-la", method = RequestMethod.POST)
	public String continuarLA(Model model, PalabraEntity palabraEntity) {

		PalabraEntity palabraBd = palabraService.findById(palabraEntity.getPalabraId());
		ValidacionEntity validacionEntity = new ValidacionEntity();
		validacionEntity.setPalabra(palabraBd);
		validacionEntity.setTraduccion(palabraEntity.getNombre());

		if (palabraBd.getNombre().equalsIgnoreCase(palabraEntity.getNombre())) {
			validacionEntity.setEstado(true);
		} else {
			validacionEntity.setEstado(false);
		}

		validacionService.insert(validacionEntity);
		return "redirect:/practicar-la";
	}

	@RequestMapping(value = "/nuevo-ln", method = RequestMethod.GET)
	public String empezarNuevoLN() {
		validacionService.deleteAll();
		return "redirect:/practicar-ln";
	}
	
	@RequestMapping(value = "/nuevo-la", method = RequestMethod.GET)
	public String empezarNuevoLA() {
		validacionService.deleteAll();
		return "redirect:/practicar-la";
	}

	@RequestMapping(value = "/reinicio", method = RequestMethod.GET)
	public String restaurarTodo() {
		validacionService.deleteAll();
		palabraService.deleteAll();
		historialService.deleteAll();
		return "redirect:/";
	}
}
