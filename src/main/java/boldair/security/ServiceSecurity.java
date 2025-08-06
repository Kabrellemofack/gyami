package boldair.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import boldair.dao.DaoUtilisateur;
import boldair.data.Utilisateur;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ServiceSecurity implements UserDetailsService {

	// On utilise uniquement le DAO pour l'objet Utilisateur
	private final DaoUtilisateur daoUtilisateur;

	@Override
	public UserDetails loadUserByUsername( String username ) throws UsernameNotFoundException {

		// 1. Chercher l'utilisateur dans la base de données
		// On essaie de trouver l'utilisateur par son email, car c'est généralement
		// l'identifiant unique pour la connexion.
		Utilisateur utilisateur = daoUtilisateur.findByEmail( username );

		// 2. Si l'utilisateur n'est pas trouvé, on lève une exception
		if ( utilisateur == null ) {
			throw new UsernameNotFoundException( "Le compte '" + username + "' n'existe pas" );
		}

		// 3. Définir les rôles de l'utilisateur
		List<String> roles = new ArrayList<>();
		roles.add( "USER" );

		// Si vous aviez un champ pour le rôle dans votre objet Compte,
		// il faudrait l'ajouter ici pour l'objet Utilisateur. Par exemple :
		// if (utilisateur.isRoleAdmin()) {
		// roles.add("ADMIN");
		// }

		// 4. Construire l'objet UserDetails pour Spring Security
		// On utilise l'email comme nom d'utilisateur et le mot de passe de l'objet
		// Utilisateur.
		UserDetails userDetails = User.withUsername( utilisateur.getEmail() )
				.password( utilisateur.getMotdepasse() )
				.roles( roles.toArray( new String[0] ) )
				.build();

		return userDetails;
	}
}
