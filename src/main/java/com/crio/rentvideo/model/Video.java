package com.crio.rentvideo.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor @AllArgsConstructor @Builder


public class Video {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String title;
	
	@Column(nullable = false)
	private String director;
	
	@Column(nullable = false)
	private String genre;
	
    @Column(name = "is_available", nullable = false)
    @Builder.Default
    private boolean available = true;
}
	

	
	


