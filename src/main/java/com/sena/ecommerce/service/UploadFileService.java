package com.sena.ecommerce.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	private String folder = "images/";

	public String saveImages(MultipartFile file, String nombre) throws IOException {
		// validacion de imagen
		if (!file.isEmpty()) {
			byte[] bytes = file.getBytes();
			// Sanitizar los nombres para evitar caracteres ilegales en Windows (como las comillas ")
			String safeNombre = nombre.replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
			String safeFilename = file.getOriginalFilename().replaceAll("[^a-zA-Z0-9\\.\\-]", "_");
			String finalName = safeNombre + "_" + safeFilename;
			// variable path que redirige al direcctorio, se importa el path de .nio.file
			Path path = Paths.get(folder + finalName);
			Files.write(path, bytes);
			return finalName;
		}
		return "default.jpg";
	}

	// metodo para eliminar imagen de producto
	public void deleteImage(String nombre) {
		String ruta = "images/";
		File file = new File(ruta + nombre);
		file.delete();
	}
}
