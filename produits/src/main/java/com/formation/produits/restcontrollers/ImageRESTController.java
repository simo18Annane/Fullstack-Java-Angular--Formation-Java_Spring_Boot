package com.formation.produits.restcontrollers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.formation.produits.entities.Image;
import com.formation.produits.entities.Produit;
import com.formation.produits.service.ImageService;
import com.formation.produits.service.ProduitService;

@RestController
@RequestMapping("/api/image")
@CrossOrigin(origins = "*")
public class ImageRESTController {

    @Autowired
    ImageService imageService;

    @Autowired
    ProduitService produitService;

    @RequestMapping(value = "/upload", method = RequestMethod.POST)
    public Image uploadImage(@RequestParam("image")MultipartFile file) throws IOException {
        return imageService.uploadImage(file);
    }

    @RequestMapping(value = "/get/info/{id}", method = RequestMethod.GET)
    public Image getImageDetails(@PathVariable("id") Long id) throws IOException {
        return imageService.getImageDetails(id);
    }

    @RequestMapping(value = "/load/{id}", method = RequestMethod.GET)
    public ResponseEntity<byte[]> getImage(@PathVariable("id") Long id) throws IOException {
        return imageService.getImage(id);
    }

    @RequestMapping(value = "/delete/{id}", method = RequestMethod.DELETE)
    public void deleteImage(@PathVariable("id") Long id) {
        imageService.deleteImage(id);
    }

    @RequestMapping(value = "/update", method = RequestMethod.PUT)
    public Image updateImage(@RequestParam("image")MultipartFile file) throws IOException {
        return imageService.uploadImage(file);
    }

    @PostMapping(value = "/uploadImageProd/{idProd}")
    public Image uploadMultiImages(@RequestParam("image")MultipartFile file, @PathVariable("idProd") Long idProd) throws IOException {
        return imageService.uploadImageProd(file, idProd);
    }

    @RequestMapping(value = "/getImagesProd/{idProd}", method = RequestMethod.GET)
    public List<Image> getImagesProd(@PathVariable("idProd") Long idProd) throws IOException {
        return imageService.getImagesParProd(idProd);
    }

    //stockage des images dans un fichier (ca sera mieux de faire ce traitement dans la couche service)
    @RequestMapping(value = "/uploadFS/{id}", method = RequestMethod.POST)
    public void uploadImageFS(@RequestParam("image") MultipartFile file, @PathVariable("id") Long id) throws IOException {
        Produit p = produitService.getProduit(id);
        p.setImagePath(id + ".jpd");
        Files.write(Paths.get(System.getProperty("user.home")+"/images/"+p.getImagePath()), file.getBytes());
        produitService.saveProduit(p);
    }

    @RequestMapping(value = "/loadfromFS/{id}", method = RequestMethod.GET, produces = MediaType.IMAGE_JPEG_VALUE)
    public byte[] getImagesFS(@PathVariable("id") Long id) throws IOException {
        Produit p = produitService.getProduit(id);
        return Files.readAllBytes(Paths.get(System.getProperty("user.home")+"/images/"+p.getImagePath()));
    }

}
