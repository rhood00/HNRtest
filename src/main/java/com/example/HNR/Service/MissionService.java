package com.example.HNR.Service;

import com.example.HNR.Model.Mission;
import com.example.HNR.Repository.MissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor          // ⇢ injection par constructeur (plus de @Autowired)
@Transactional                    // ⇢ garantit l’atomicité quand tu modifies la mission
public class MissionService {

    private final MissionRepository missionRepository;

    /* ---------- CREATE ---------- */
    public Mission createMission(Mission mission) {
        // Si l’appelant n’a pas fourni de date d’envoi, on met "maintenant"
        if (mission.getDateEnvoi() == null) {
            mission.setDateEnvoi(new Date());
        }
        return missionRepository.save(mission);
    }

    /* ---------- READ ---------- */
    public Optional<Mission> findById(String id)                      { return missionRepository.findById(id); }
    public List<Mission>     findAll()                                { return missionRepository.findAll(); }

    public List<Mission> findByCreateur(String createurId) {
        // Champ "Userid" dans le modèle ⇒ méthode "findByUserid" dans le repo
        return missionRepository.findByUserid(createurId);
    }

    public List<Mission> findByPrefecture(String prefecture) {
        return missionRepository.findByPrefecture(prefecture);
    }

    public List<Mission> findByCommune(String commune) {
        return missionRepository.findByCommune(commune);
    }

    public List<Mission> findByUtilisateurAssigne(String utilisateurId) {
        // Champ "UserAssigned" ⇒ méthode "findByUserAssigned"
        return missionRepository.findByUserAssigned(utilisateurId);
    }

    public List<Mission> findByDateEnvoiBetween(Date start, Date end) {
        return missionRepository.findByDateEnvoiBetween(start, end);
    }

    public List<Mission> findRecentMissions() {
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, -30);
        return missionRepository.findByDateEnvoiAfter(cal.getTime());
    }

    public List<Mission> findMissionsWithReport() {
        return missionRepository.findByRapportPDFNotNull();
    }

    public long countByStatut(String statut) {
        return missionRepository.countByStatut(statut);
    }

    /* ---------- UPDATE (PATCH) ---------- */
    public Mission updateMission(String id, Mission patch) {
        Mission mission = missionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mission non trouvée : " + id));

        if (patch.getDateEnvoi() != null)     mission.setDateEnvoi(patch.getDateEnvoi());
        if (patch.getPrefecture() != null)    mission.setPrefecture(patch.getPrefecture());
        if (patch.getCommune() != null)       mission.setCommune(patch.getCommune());
        if (patch.getRapportPDF() != null)    mission.setRapportPDF(patch.getRapportPDF());
        if (patch.getUserAssigned() != null)  mission.setUserAssigned(patch.getUserAssigned());
        if (patch.getStatut() != null)        mission.setStatut(patch.getStatut());

        return missionRepository.save(mission);
    }

    /* ---------- DELETE ---------- */
    public void deleteMission(String id) {
        Mission mission = missionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mission non trouvée : " + id));
        missionRepository.delete(mission);
    }

    /* ---------- HELPERS ---------- */
    public void assignUserToMission(String missionId, String userId) {
        Mission mission = missionRepository.findById(missionId)
                .orElseThrow(() -> new IllegalArgumentException("Mission non trouvée : " + missionId));

        if (!mission.getUserAssigned().contains(userId)) {
            mission.getUserAssigned().add(userId);
            missionRepository.save(mission);
        }
    }

    public void removeUserFromMission(String missionId, String userId) {
        Mission mission = missionRepository.findById(missionId)
                .orElseThrow(() -> new IllegalArgumentException("Mission non trouvée : " + missionId));

        if (mission.getUserAssigned().remove(userId)) {
            missionRepository.save(mission);
        }
    }
}
