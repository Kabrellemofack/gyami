package boldair.util;

import java.io.Serializable;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Paging implements Serializable {

	private static final long serialVersionUID = 1L; // Ajout du champ serialVersionUID

	private int		pageNum		= 1;
	private int		pageSize	= 15;
	private String	search		= "";

	// setters
	public void setPageSize( int pageSize ) {
		this.pageSize = pageSize;
		pageNum = 1;
	}

	public void setSearch( String search ) {
		this.search = search;
		pageNum = 1;
	}
}
