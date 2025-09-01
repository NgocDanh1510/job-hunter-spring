package edu.iuh.jobhunter.service;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import edu.iuh.jobhunter.domain.Skill;
import edu.iuh.jobhunter.domain.response.ResultPaginationDTO;
import edu.iuh.jobhunter.repository.SkillRepository;
import edu.iuh.jobhunter.util.error.IdInvalidException;

import java.util.Optional;

@Service
public class SkillService {
    private final SkillRepository skillRepository;

    public SkillService(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    public boolean isNameExists(String name) {
        return this.skillRepository.existsByName(name);
    }

    public Skill fetchSkillById(Long id) {
        Optional<Skill> skill = this.skillRepository.findById(id);
        if (skill.isPresent()) {
            return skill.get();
        }
        return null;
    }

    public Skill createSkill(Skill skill) {
        return this.skillRepository.save(skill);
    }


    public Skill updateSkill(Skill skill) {
        return this.skillRepository.save(skill);
    }

    public ResultPaginationDTO fetchAllSkill(Specification<Skill> spec, Pageable pageable) {
        Page<Skill> skillPage = this.skillRepository.findAll(spec, pageable);
        ResultPaginationDTO rs = new ResultPaginationDTO();
        ResultPaginationDTO.Meta mt = new ResultPaginationDTO.Meta();
        mt.setPage(pageable.getPageNumber() + 1);
        mt.setPageSize(pageable.getPageSize());

        mt.setPages(skillPage.getTotalPages());
        mt.setTotal(skillPage.getTotalElements());
        rs.setMeta(mt);
        rs.setResult(skillPage.getContent());
        return rs;
    }

    public void deleteSkill(long id) {
        Optional<Skill> skill = this.skillRepository.findById(id);
        Skill currentSkill = skill.get();
        currentSkill.getJobs().forEach(job -> job.getSkills().remove(currentSkill));
        this.skillRepository.delete(currentSkill);
    }
}

