package assignments;
import java.util.*;
interface searchable{
	public boolean SearchBykeyword(String Keyword);
}
abstract class MediaItem implements searchable{
	protected String title;
	protected int releasedate;
	protected double rating;
	public MediaItem(String title,int releasedate,double rating) {
		this.title=title;
		this.releasedate=releasedate;
		this.rating=rating;
	}
	public String gettitle() {
		return title;
	}
	public int getreleasedate() {
		return releasedate;
	}
	public double getrating() {
		return rating;
	}
}
class Song extends MediaItem{
	private String artist;
	private String album;
	private int duration;
	public Song(String title,int releasedate,double rating,String artist,String album,int duration) {
		super(title,releasedate,rating);
		this.artist=artist;
		this.album=album;
		this.duration=duration;
		
	}
	public String getartist() {
		return artist;
	}
	public String getalbum() {
		return album;
		
	}
	public int getduration() {
		return duration;
	}
	@Override
	public boolean SearchBykeyword(String Keyword) {
		Keyword=Keyword.toLowerCase();
		return title.toLowerCase().contains(Keyword)||artist.toLowerCase().contains(Keyword)||album.toLowerCase().contains(Keyword);
	}
}
class SongSorter{
	public static void Sortbyattribute(List<Song> songs,String attribute,String order) {
		Comparator<Song> comparator = null;
		switch(attribute.toLowerCase()) {
		case "title":
			comparator = Comparator.comparing(s->s.gettitle().toLowerCase());
			break;
		case "artist":
			comparator = Comparator.comparing(s->s.getartist().toLowerCase());
			break;
		case "duration":
			comparator = Comparator.comparingInt(Song :: getduration);
			break;
	}
		if(comparator==null) return;
		if(order.equalsIgnoreCase("desc")) {
			comparator=comparator.reversed();
		}
		Collections.sort(songs,comparator);
}
}

public class day4_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 List<Song> playlist = new ArrayList<>();

	        playlist.add(new Song(
	                "Blinding Lights",
	                2019,
	                4.5,
	                "The Weeknd",
	                "After Hours",
	                200));

	        playlist.add(new Song(
	                "Shape of You",
	                2017,
	                4.6,
	                "Ed Sheeran",
	                "Divide",
	                240));

	        playlist.add(new Song(
	                "Levitating",
	                2020,
	                4.4,
	                "Dua Lipa",
	                "Future Nostalgia",
	                203));
	  String Keyword="Weeknd";
	  System.out.println("Search Results:");
      for (Song s : playlist) {
          if (s.SearchBykeyword(Keyword)) {
              System.out.println(s.gettitle());
          }
      }

      // 🔃 SORT
      SongSorter.Sortbyattribute(playlist, "title", "asc");

      System.out.println("\nAfter Sorting:");
      for (Song s : playlist) {
          System.out.println(s.gettitle());
      }
	}

}


/*
Problem Statement

Design a system to manage songs in a playlist.

Requirements

Interface Searchable

Abstract class MediaItem with:

title

releaseDate

rating

Class Song that:

Extends MediaItem

Attributes:

artist

album

duration

Search keyword should match:

title

artist

album

Sorting attributes:

title

artist

duration

Sorting order: asc / desc

*/