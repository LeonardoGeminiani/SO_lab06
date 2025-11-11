

### Creazione di un nuovo local branch che tracci origin/feature

```sh
git checkout -b feature origin/feature
```
Out:

```sh
branch 'feature' set up to track 'origin/feature'.
Switched to a new branch 'feature'
```

Quindi la situazione attuale è:

```sh
* bed943f (HEAD -> feature, origin/feature) Print author information
| * 8e0f29c (origin/master, origin/HEAD, master) Change HelloWorld to print the number of available processors
|/  
* d956df6 Create .gitignore
* 700ee0b Create HelloWorld
```
---

### Merge

```sh
git merge feature
```
Out:
```sh
Auto-merging HelloWorld.java
CONFLICT (content): Merge conflict in HelloWorld.java
Automatic merge failed; fix conflicts and then commit the result.
```

Il file in questo momento contiene:
```java
public final class HelloWorld {

	private static final String AUTHOR = "Danilo Pianini";

	public static void main(final String[] args) {
<<<<<<< HEAD
		System.out.println("This program is running in a PC with " + procNumber() + " logic processors!");
	}

	public static int procNumber() {
		return Runtime.getRuntime().availableProcessors();
=======
		System.out.println("This program has been realised by " + AUTHOR);
>>>>>>> feature
	}

}

```

---

### Risoluzione del conflitto


```java
public final class HelloWorld {

	private static final String AUTHOR = "Danilo Pianini";

	public static void main(final String[] args) {
		System.out.println("This program has been realised by " + AUTHOR);

		System.out.println("This program is running in a PC with " + procNumber() + " logic processors!");
	}

	public static int procNumber() {
		return Runtime.getRuntime().availableProcessors();
	}
}

```

### Push e settaggio del branch come upstream

```sh
git push -u myRepo master
```
Out:

```sh
Enumerating objects: 15, done.
Counting objects: 100% (15/15), done.
Delta compression using up to 16 threads
Compressing objects: 100% (11/11), done.
Writing objects: 100% (15/15), 1.56 KiB | 1.56 MiB/s, done.
Total 15 (delta 4), reused 10 (delta 2), pack-reused 0 (from 0)
remote: Resolving deltas: 100% (4/4), done.
To https://github.com/LeonardoGeminiani/fix-merge-conflict.git
 * [new branch]      master -> master
branch 'master' set up to track 'myRepo/master'.
```

Quindi la situazione attuale è:
```sh
*   f931ee5 (HEAD -> master, myRepo/master) fix merge conflict
|\  
| * bed943f (origin/feature, feature) Print author information
* | 8e0f29c (origin/master, origin/HEAD) Change HelloWorld to print the number of available processors
|/  
* d956df6 Create .gitignore
* 700ee0b Create HelloWorld
```