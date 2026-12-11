	# @author Serena Chi
	# @version 5/22/26
	.data
	varx: .word 0
	vary: .word 0
	varignore: .word 0
	.text
	.globl main
main:
	li $v0, 2
	sw $v0 varx         # writes to memory
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	li $v0, 1
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	sw $v0 vary         # writes to memory
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 vary     # loads variable from memory
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	sw $v0 varx         # writes to memory
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 vary     # loads variable from memory
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	mul $v0 $t0 $v0
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 vary     # loads variable from memory
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	ble $t0 $v0 endif1
	lw $v0 varx     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 vary     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
endif1:
	li $v0, 0
	sw $v0 varx         # writes to memory
while2:
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	li $v0, 10
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	bge $t0 $v0 endif2
	lw $v0 varx     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	li $v0, 1
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	sw $v0 varx         # writes to memory
	j while2     # continues while loop
endif2:
	lw $v0 vary     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	subu $sp $sp 4
	sw $ra ($sp)             # push $ra onto the Stack
	li $v0, 4
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 vary     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	jal procAdd
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $ra ($sp)
	addu $sp $sp 4             # pop to $ra from the Stack
	sw $v0 varignore         # writes to memory
	lw $v0 varx     # loads variable from memory
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	li $v0 10
	syscall
procAdd:
	subu $sp $sp 4
	sw $zero ($sp)             # push $zero onto the Stack
	subu $sp $sp 4
	sw $zero ($sp)             # push $zero onto the Stack
	lw $v0 16($sp)     # load local var y
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 12($sp)     # load local var w
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 8($sp)     # load local var z
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $v0 varx     # loads variable from memory
	subu $sp $sp 4
	sw $v0 ($sp)             # push $v0 onto the Stack
	lw $v0 20($sp)     # load local var y
	lw $t0 ($sp)
	addu $sp $sp 4             # pop to $t0 from the Stack
	addu $v0 $t0 $v0
	sw $v0 varx         # writes to memory
	lw $v0 varx     # loads variable from memory
	sw $v0 0($sp)     # write to local var temp
	lw $v0 0($sp)     # load local var temp
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	li $v0 5
	syscall           # takes in integer from user
	sw $v0 0($sp)     # write to local var temp
	lw $v0 0($sp)     # load local var temp
	move $a0, $v0
	li $v0 1
	syscall        # print number
	li $v0, 11
	li $a0, 10
	syscall        # print newline
	lw $a0 ($sp)
	addu $sp $sp 4             # pop to $a0 from the Stack
	lw $v0 ($sp)
	addu $sp $sp 4             # pop to $v0 from the Stack
	jr $ra
