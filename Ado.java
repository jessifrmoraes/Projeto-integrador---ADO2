package ado;

import java.util.Scanner;

public class Ado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner leia = new Scanner(System.in);
		
		int op,opJogo,hp=100,xp=0;
		
		do {
			System.out.println("\nMENU PRINCIPAL:");
			System.out.println("\n1.Instruções");
			System.out.println("\n2.Jogar");
			System.out.println("\n3.Créditos");
			System.out.println("\n4.Sair");
			System.out.println("\nEscolha uma opção: ");
			op = leia.nextInt();
			
			switch(op){
			
			case 1:
				System.out.println("\nInstruções:");
				System.out.println("\nExplore para ganhar XP e perder HP");
				System.out.println("\nDescanse para recuperar HP");
				System.out.println("\nSe seu HP chegar a 0, você morre e o jogo acaba");
				break;
				
			case 2:
				//SubMenu
				do {
				System.out.println("\nJogo:");
				System.out.println("\nHP:" +hp+"|XP:"+xp);
				System.out.println("\n1.Explorar");
				System.out.println("\n2.Descansar");
				System.out.println("\n3.Voltar ao menu principal");
				System.out.println("\nEscolha uma opção:");
				opJogo = leia.nextInt();
				
				switch(opJogo) {
				case 1:
					hp-=10;
					xp+=20;
					System.out.println("\nVocê explorou! E conseguiu -10 HP / +20 XP");
					if(hp<0) {
						System.out.println("\nVocê morreu...");
					}
					break;
				case 2:
					hp+=15;
					System.out.println("\nVocê descansou! E conseguiu +15 HP");
					break;
				case 3:
					System.out.println("\nVoltando para menu principal...");
					break;
					
					default:
						System.out.println("\nOpção Inválida...");
						
				}
				
				}while(opJogo !=3 && hp>0);
				break;
					
				
			case 3:
				System.out.println("\nCréditos");
				System.out.println("\nProjeto desenvolvido para ADO2.");
				System.out.println("\nPelas alunas: Ana Clara Oliveira e Jéssica Moraes");
				break;
				
			case 4:
				System.out.println("\nJogo encerrado...");
				break;
				
				default:
					System.out.println("\nOpção Inválida...");
					
			}
		}while (op !=4 && hp>0);		
			
			
			}
			
		

	}


