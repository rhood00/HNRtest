package com.example.HNR.Service;

import com.example.HNR.Model.Changement;
import com.example.HNR.Model.TypeExtension;
import com.example.HNR.Repository.ChangementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor           // ⬅️ génère un constructeur pour les champs final
public class ChangementService {

    private final ChangementRepository changementRepository;
    private final DouarService douarService;

    //creer un changement
    public Changement createChangement(Changement changement) {
        Changement saved = changementRepository.save(changement);
        douarService.addChangementToDouar(saved.getDouarId(), saved.getCodeChangement());
        return saved;
    }

    public Optional<Changement> findById(String id)                     { return changementRepository.findById(id); }
    public List<Changement>    findAll()                                { return changementRepository.findAll(); }
    public List<Changement>    findByType(TypeExtension type)           { return changementRepository.findByType(type); }
    public List<Changement>    findByDouar(String douarId)              { return changementRepository.findByDouarId(douarId); }
    public List<Changement>    findBySurfaceGreaterThanEqual(double s ) { return changementRepository.findBySurfaceGreaterThanEqual(s); }
    public List<Changement>    findChangementsWithBothPhotos()          { return changementRepository.findChangementsWithBothPhotos(); }
    public long                countByType(TypeExtension type)          { return changementRepository.countByType(type); }

    public double getTotalSurfaceByDouar(String douarId) {
        return changementRepository.findSurfacesByDouarId(douarId)
                .stream()
                .mapToDouble(Changement::getSurface)
                .sum();
    }


    public Changement updateChangement(String id, Changement patch) {
        Changement ch = changementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Changement non trouvé : " + id));

        if (patch.getType()       != null) ch.setType(patch.getType());
        if (patch.getSurface()    >  0   ) ch.setSurface(patch.getSurface());
        if (patch.getPhotoBefore()!= null) ch.setPhotoBefore(patch.getPhotoBefore());
        if (patch.getPhotoAfter() != null) ch.setPhotoAfter(patch.getPhotoAfter());
        if (patch.getDateBefore() != null) ch.setDateBefore(patch.getDateBefore());
        if (patch.getDateAfter()  != null) ch.setDateAfter(patch.getDateAfter());

        return changementRepository.save(ch);
    }


    public void deleteChangement(String id) {
        Changement ch = changementRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Changement non trouvé : " + id));
        changementRepository.delete(ch);
    }
}
